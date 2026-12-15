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
public final class kwc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kwc(Object obj, Object obj2, byte b) {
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
                jyc jycVar = (jyc) this.b;
                String str = (String) this.c;
                jycVar.n0 = false;
                if (jycVar.c == 0) {
                    ayc aycVar = jycVar.O;
                    if (aycVar != null) {
                        aycVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    jycVar.j0 = str.trim();
                    jycVar.k0 = jycVar.b().size();
                    ayc aycVar2 = jycVar.O;
                    if (aycVar2 != null) {
                        aycVar2.setRevertShown(true);
                        jycVar.O.setRebuildNext(true);
                    }
                    jycVar.r();
                    ayc aycVar3 = jycVar.O;
                    if (aycVar3 != null) {
                        aycVar3.setRebuildNext(false);
                        jycVar.O.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    cg4.b("VoiceLive: field: style failed");
                    ayc aycVar4 = jycVar.O;
                    if (aycVar4 != null) {
                        aycVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 2:
                jyc jycVar2 = (jyc) this.b;
                ayc aycVar5 = (ayc) this.c;
                if (jycVar2.c == 0 && jycVar2.O == aycVar5 && aycVar5.Q) {
                    aycVar5.Q = false;
                    aycVar5.e0 = -1;
                    aycVar5.invalidate();
                    return;
                }
                return;
            case 3:
                n7 n7Var = (n7) this.c;
                if (((jyc) this.b).b0 == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 4:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 5:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((vmc) this.c);
                return;
            case 6:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                hza hzaVar = (hza) ((hzc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new kwc(hzaVar, atomicBoolean, (byte) 7), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 7:
                hza hzaVar2 = (hza) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (hzaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) hzaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 8:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((vmc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 9:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ki6.M0(2131748497, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new th6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 10:
                ((om5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 11:
                as7[] as7VarArr = (as7[]) this.b;
                as7VarArr[0].setOnDismissListener(new bj8((TLRPC.User) this.c, (byte) 17));
                as7VarArr[0].dismiss();
                return;
            case 12:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 13:
                ((v1d) this.b).e((Canvas) this.c);
                return;
            case 14:
                ((v1d) this.b).f((Canvas) this.c);
                return;
            case 15:
                ((ViewGroup) this.c).removeView(((g2d) this.b).h);
                return;
            case 16:
                j2d j2dVar = (j2d) this.b;
                l2d l2dVar = (l2d) this.c;
                j2dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = j2dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = j2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, j2dVar.j);
                        EGLSurface eGLSurface2 = l2dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(j2dVar.i, eGLSurface2);
                        }
                        l2dVar.h = EGL14.EGL_NO_SURFACE;
                        if (j2dVar.f.length == 0) {
                            j2dVar.b();
                        }
                    }
                    return;
                } finally {
                    l2dVar.b.release();
                }
            case 17:
                ((cnc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 18:
                r3d r3dVar = (r3d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!r3dVar.b1 && userFull != null) {
                    r3dVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    r3dVar.d(cardVar);
                    return;
                }
                return;
            case 19:
                v3d v3dVar = (v3d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof m1d) {
                    v3dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(2131623990, ki6.M0(2131742641, null), ki6.M0(2131742640, null)).j();
                    }
                }
                v3dVar.finishFragment();
                return;
            case 20:
                b4d b4dVar = (b4d) this.b;
                b4dVar.getClass();
                ((s95) this.c).C();
                b4dVar.a.h3.O(true);
                return;
            case 21:
                b4d b4dVar2 = (b4d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b4dVar2.getResourceProvider(), b4dVar2.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131742684, null);
                alertDialog$Builder.a.U = ki6.M0(2131742686, null);
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.j(ki6.M0(2131742689, null), new a1a(b4dVar2, (c) this.c, (byte) 29));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                ((de[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((j5d) this.b).h);
                return;
            case 24:
                b7d b7dVar = (b7d) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    b7dVar.a.F0(true);
                    return;
                }
                return;
            case 25:
                g7d g7dVar = (g7d) this.b;
                String str2 = (String) this.c;
                g7dVar.d.clear();
                g7dVar.e.clear();
                g7dVar.f = true;
                g7dVar.F(str2, "", true);
                g7dVar.h = str2;
                g7dVar.f();
                g7dVar.E = null;
                return;
            case 26:
                g7d g7dVar2 = (g7d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = g7dVar2.F;
                oj7.s1(WallpapersListActivity.r0(wallpapersListActivity)).k4(tL_contacts_resolvedPeer.users, false);
                oj7.s1(WallpapersListActivity.s0(wallpapersListActivity)).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = g7dVar2.y;
                g7dVar2.y = null;
                g7dVar2.F(str3, "", false);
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
                if (((w8d) this.c).b() == null) {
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
