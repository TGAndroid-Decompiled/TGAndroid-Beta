package defpackage;

import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class l9d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public l9d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        PowerManager.WakeLock wakeLock;
        float f;
        boolean z = true;
        switch (this.a) {
            case 0:
                u9d u9dVar = (u9d) this.b;
                String str = (String) this.c;
                u9dVar.q0 = false;
                if (u9dVar.c == 0) {
                    j9d j9dVar = u9dVar.R;
                    if (j9dVar != null) {
                        j9dVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    u9dVar.m0 = str.trim();
                    u9dVar.n0 = u9dVar.a().size();
                    j9d j9dVar2 = u9dVar.R;
                    if (j9dVar2 != null) {
                        j9dVar2.setRevertShown(true);
                        u9dVar.R.setRebuildNext(true);
                    }
                    u9dVar.r();
                    j9d j9dVar3 = u9dVar.R;
                    if (j9dVar3 != null) {
                        j9dVar3.setRebuildNext(false);
                        u9dVar.R.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    rk4.b("VoiceLive: field: style failed");
                    j9d j9dVar4 = u9dVar.R;
                    if (j9dVar4 != null) {
                        j9dVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 1:
                u9d u9dVar2 = (u9d) this.b;
                j9d j9dVar5 = (j9d) this.c;
                if (u9dVar2.c == 0 && u9dVar2.R == j9dVar5 && j9dVar5.T) {
                    j9dVar5.T = false;
                    j9dVar5.h0 = -1;
                    j9dVar5.invalidate();
                    return;
                }
                return;
            case 2:
                n7 n7Var = (n7) this.c;
                if (((u9d) this.b).e0 == n7Var) {
                    cn.I3(n7Var);
                    return;
                }
                return;
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((vwc) this.c);
                return;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                f5b f5bVar = (f5b) ((sad) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new l9d(f5bVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                f5b f5bVar2 = (f5b) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (f5bVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) f5bVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((vwc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(uo6.M0(2131748418, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new do6(cn.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((js5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                tgd tgdVar = new tgd();
                tgdVar.v0((TL_wallet.nftItem) this.c);
                ((ycd) this.b).presentFragment(tgdVar);
                return;
            case 11:
                az7[] az7VarArr = (az7[]) this.b;
                az7VarArr[0].setOnDismissListener(new fq8((TLRPC.User) this.c, (byte) 18));
                az7VarArr[0].dismiss();
                return;
            case 12:
                ((zz0) this.b).a((Canvas) this.c);
                return;
            case 13:
                ((hdd) this.b).e((Canvas) this.c);
                return;
            case 14:
                ((hdd) this.b).f((Canvas) this.c);
                return;
            case 15:
                ((ViewGroup) this.c).removeView(((sdd) this.b).h);
                return;
            case 16:
                udd uddVar = (udd) this.b;
                wdd wddVar = (wdd) this.c;
                uddVar.getClass();
                try {
                    EGLDisplay eGLDisplay = uddVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = uddVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uddVar.j);
                        EGLSurface eGLSurface2 = wddVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(uddVar.i, eGLSurface2);
                        }
                        wddVar.h = EGL14.EGL_NO_SURFACE;
                        if (uddVar.f.length == 0) {
                            uddVar.b();
                        }
                    }
                    return;
                } finally {
                    wddVar.b.release();
                }
            case 17:
                ((cxc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 18:
                dfd dfdVar = (dfd) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!dfdVar.e1 && userFull != null) {
                    dfdVar.G1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    dfdVar.d(cardVar);
                    return;
                }
                return;
            case 19:
                hfd hfdVar = (hfd) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ycd) {
                    hfdVar.getClass();
                    if (b61.a(eVar)) {
                        b61.b0(eVar).I(2131623990, uo6.M0(2131742531, null), uo6.M0(2131742530, null)).j();
                    }
                }
                hfdVar.finishFragment();
                return;
            case 20:
                pfd pfdVar = (pfd) this.b;
                pfdVar.getClass();
                ((lf5) this.c).C();
                pfdVar.a.j3.O(true);
                return;
            case 21:
                pfd pfdVar2 = (pfd) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pfdVar2.getResourceProvider(), pfdVar2.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131742574, null);
                alertDialog$Builder.a.X = uo6.M0(2131742576, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131742579, null), new jfd(pfdVar2, (c) this.c, (byte) 2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                ((ef[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((xgd) this.b).h);
                return;
            case 24:
                oid oidVar = (oid) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    oidVar.a.M0(true);
                    return;
                }
                return;
            case 25:
                tid tidVar = (tid) this.b;
                String str2 = (String) this.c;
                tidVar.d.clear();
                tidVar.e.clear();
                tidVar.f = true;
                tidVar.F(str2, "", true);
                tidVar.h = str2;
                tidVar.f();
                tidVar.H = null;
                return;
            case 26:
                tid tidVar2 = (tid) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = tidVar2.I;
                cq7.w1(WallpapersListActivity.y0(wallpapersListActivity)).p4(tL_contacts_resolvedPeer.users, false);
                cq7.w1(WallpapersListActivity.z0(wallpapersListActivity)).i4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = tidVar2.y;
                tidVar2.y = null;
                tidVar2.F(str3, "", false);
                return;
            case 27:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i2 = iArr2[0];
                if (i2 != 0) {
                    connectionsManager.cancelRequest(i2, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 28:
                ((vv) this.b).j0.a((Integer) this.c);
                return;
            default:
                c8 c8Var = (c8) this.b;
                if (((hkd) this.c).b() == null) {
                    z = false;
                }
                c8Var.setEnabled(z);
                ViewPropertyAnimator animate = c8Var.animate();
                if (c8Var.isEnabled()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f);
                return;
        }
    }
}
