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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class qxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qxc(Object obj, Object obj2, byte b) {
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
                wxc wxcVar = (wxc) this.b;
                nxc nxcVar = (nxc) this.c;
                if (wxcVar.c == 0 && wxcVar.L == nxcVar && nxcVar.Q) {
                    nxcVar.Q = false;
                    nxcVar.e0 = -1;
                    nxcVar.invalidate();
                    return;
                }
                return;
            case 1:
                n7 n7Var = (n7) this.c;
                if (((wxc) this.b).Y == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 2:
                wxc wxcVar2 = (wxc) this.b;
                String str = (String) this.c;
                wxcVar2.k0 = false;
                if (wxcVar2.c == 0) {
                    nxc nxcVar2 = wxcVar2.L;
                    if (nxcVar2 != null) {
                        nxcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    wxcVar2.g0 = str.trim();
                    wxcVar2.h0 = wxcVar2.b().size();
                    nxc nxcVar3 = wxcVar2.L;
                    if (nxcVar3 != null) {
                        nxcVar3.setRevertShown(true);
                        wxcVar2.L.setRebuildNext(true);
                    }
                    wxcVar2.p();
                    nxc nxcVar4 = wxcVar2.L;
                    if (nxcVar4 != null) {
                        nxcVar4.setRebuildNext(false);
                        wxcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    zf4.b("VoiceLive: field: style failed");
                    nxc nxcVar5 = wxcVar2.L;
                    if (nxcVar5 != null) {
                        nxcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((jmc) this.c);
                return;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                jgc jgcVar = (jgc) ((uyc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new qxc(jgcVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                jgc jgcVar2 = (jgc) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (jgcVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) jgcVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((jmc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(fi6.M0(2131748497, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new oh6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((jm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                ur7[] ur7VarArr = (ur7[]) this.b;
                ur7VarArr[0].setOnDismissListener(new vi8((TLRPC.User) this.c, (byte) 17));
                ur7VarArr[0].dismiss();
                return;
            case 11:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((i1d) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((i1d) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((t1d) this.b).h);
                return;
            case 15:
                v1d v1dVar = (v1d) this.b;
                x1d x1dVar = (x1d) this.c;
                v1dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = v1dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = v1dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, v1dVar.j);
                        EGLSurface eGLSurface2 = x1dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(v1dVar.i, eGLSurface2);
                        }
                        x1dVar.h = EGL14.EGL_NO_SURFACE;
                        if (v1dVar.f.length == 0) {
                            v1dVar.b();
                        }
                    }
                    return;
                } finally {
                    x1dVar.b.release();
                }
            case 16:
                ((qmc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                e3d e3dVar = (e3d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!e3dVar.b1 && userFull != null) {
                    e3dVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    e3dVar.d(cardVar);
                    return;
                }
                return;
            case 18:
                h3d h3dVar = (h3d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof z0d) {
                    h3dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(2131623990, fi6.M0(2131742641, null), fi6.M0(2131742640, null)).j();
                    }
                }
                h3dVar.finishFragment();
                return;
            case 19:
                n3d n3dVar = (n3d) this.b;
                n3dVar.getClass();
                ((n95) this.c).C();
                n3dVar.a.h3.O(true);
                return;
            case 20:
                n3d n3dVar2 = (n3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n3dVar2.getResourceProvider(), n3dVar2.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131742684, null);
                alertDialog$Builder.a.U = fi6.M0(2131742686, null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131742689, null), new u0a(n3dVar2, (c) this.c, (byte) 29));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ((de[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((v4d) this.b).h);
                return;
            case 23:
                n6d n6dVar = (n6d) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    n6dVar.a.F0(true);
                    return;
                }
                return;
            case 24:
                s6d s6dVar = (s6d) this.b;
                String str2 = (String) this.c;
                s6dVar.d.clear();
                s6dVar.e.clear();
                s6dVar.f = true;
                s6dVar.F(str2, "", true);
                s6dVar.h = str2;
                s6dVar.f();
                s6dVar.E = null;
                return;
            case 25:
                s6d s6dVar2 = (s6d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = s6dVar2.F;
                ij7.s1(WallpapersListActivity.r0(wallpapersListActivity)).k4(tL_contacts_resolvedPeer.users, false);
                ij7.s1(WallpapersListActivity.s0(wallpapersListActivity)).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = s6dVar2.y;
                s6dVar2.y = null;
                s6dVar2.F(str3, "", false);
                return;
            case 26:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i2 = iArr2[0];
                if (i2 != 0) {
                    connectionsManager.cancelRequest(i2, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 27:
                ((tu) this.b).g0.a((Integer) this.c);
                return;
            case 28:
                c8 c8Var = (c8) this.b;
                if (((j8d) this.c).b() == null) {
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
            default:
                a8d a8dVar = (a8d) this.b;
                ij7 messagesController = a8dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = (String) this.c;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new oe7(messagesController, (byte) 2));
                a8dVar.a.h3.O(true);
                return;
        }
    }
}
