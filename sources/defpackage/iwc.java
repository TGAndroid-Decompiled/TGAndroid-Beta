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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class iwc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public iwc(Object obj, Object obj2, byte b) {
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
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((wt1) this.c);
                return;
            case 1:
                hyc hycVar = (hyc) this.b;
                String str = (String) this.c;
                hycVar.n0 = false;
                if (hycVar.c == 0) {
                    yxc yxcVar = hycVar.O;
                    if (yxcVar != null) {
                        yxcVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    hycVar.j0 = str.trim();
                    hycVar.k0 = hycVar.b().size();
                    yxc yxcVar2 = hycVar.O;
                    if (yxcVar2 != null) {
                        yxcVar2.setRevertShown(true);
                        hycVar.O.setRebuildNext(true);
                    }
                    hycVar.r();
                    yxc yxcVar3 = hycVar.O;
                    if (yxcVar3 != null) {
                        yxcVar3.setRebuildNext(false);
                        hycVar.O.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    cg4.b("VoiceLive: field: style failed");
                    yxc yxcVar4 = hycVar.O;
                    if (yxcVar4 != null) {
                        yxcVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 2:
                hyc hycVar2 = (hyc) this.b;
                yxc yxcVar5 = (yxc) this.c;
                if (hycVar2.c == 0 && hycVar2.O == yxcVar5 && yxcVar5.Q) {
                    yxcVar5.Q = false;
                    yxcVar5.e0 = -1;
                    yxcVar5.invalidate();
                    return;
                }
                return;
            case 3:
                n7 n7Var = (n7) this.c;
                if (((hyc) this.b).b0 == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 4:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 5:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((smc) this.c);
                return;
            case 6:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                fza fzaVar = (fza) ((fzc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new iwc(fzaVar, atomicBoolean, (byte) 7), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 7:
                fza fzaVar2 = (fza) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (fzaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) fzaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 8:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((smc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 9:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ii6.M0(2131748497, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new rh6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 10:
                ((mm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 11:
                yr7[] yr7VarArr = (yr7[]) this.b;
                yr7VarArr[0].setOnDismissListener(new zi8((TLRPC.User) this.c, (byte) 17));
                yr7VarArr[0].dismiss();
                return;
            case 12:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 13:
                ((t1d) this.b).e((Canvas) this.c);
                return;
            case 14:
                ((t1d) this.b).f((Canvas) this.c);
                return;
            case 15:
                ((ViewGroup) this.c).removeView(((e2d) this.b).h);
                return;
            case 16:
                g2d g2dVar = (g2d) this.b;
                i2d i2dVar = (i2d) this.c;
                g2dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = g2dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = g2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, g2dVar.j);
                        EGLSurface eGLSurface2 = i2dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(g2dVar.i, eGLSurface2);
                        }
                        i2dVar.h = EGL14.EGL_NO_SURFACE;
                        if (g2dVar.f.length == 0) {
                            g2dVar.b();
                        }
                    }
                    return;
                } finally {
                    i2dVar.b.release();
                }
            case 17:
                ((zmc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 18:
                p3d p3dVar = (p3d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!p3dVar.b1 && userFull != null) {
                    p3dVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    p3dVar.d(cardVar);
                    return;
                }
                return;
            case 19:
                t3d t3dVar = (t3d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof k1d) {
                    t3dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(2131623990, ii6.M0(2131742641, null), ii6.M0(2131742640, null)).j();
                    }
                }
                t3dVar.finishFragment();
                return;
            case 20:
                z3d z3dVar = (z3d) this.b;
                z3dVar.getClass();
                ((q95) this.c).C();
                z3dVar.a.h3.O(true);
                return;
            case 21:
                z3d z3dVar2 = (z3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z3dVar2.getResourceProvider(), z3dVar2.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131742684, null);
                alertDialog$Builder.a.U = ii6.M0(2131742686, null);
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.j(ii6.M0(2131742689, null), new y0a(z3dVar2, (c) this.c, (byte) 29));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                ((de[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((h5d) this.b).h);
                return;
            case 24:
                z6d z6dVar = (z6d) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    z6dVar.a.F0(true);
                    return;
                }
                return;
            case 25:
                e7d e7dVar = (e7d) this.b;
                String str2 = (String) this.c;
                e7dVar.d.clear();
                e7dVar.e.clear();
                e7dVar.f = true;
                e7dVar.F(str2, "", true);
                e7dVar.h = str2;
                e7dVar.f();
                e7dVar.E = null;
                return;
            case 26:
                e7d e7dVar2 = (e7d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = e7dVar2.F;
                mj7.s1(WallpapersListActivity.r0(wallpapersListActivity)).k4(tL_contacts_resolvedPeer.users, false);
                mj7.s1(WallpapersListActivity.s0(wallpapersListActivity)).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = e7dVar2.y;
                e7dVar2.y = null;
                e7dVar2.F(str3, "", false);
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
                ((tu) this.b).g0.a((Integer) this.c);
                return;
            default:
                c8 c8Var = (c8) this.b;
                if (((u8d) this.c).b() == null) {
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
