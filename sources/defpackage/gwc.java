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
public final class gwc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public gwc(Object obj, Object obj2, byte b) {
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
                mwc mwcVar = (mwc) this.b;
                dwc dwcVar = (dwc) this.c;
                if (mwcVar.c == 0 && mwcVar.L == dwcVar && dwcVar.R) {
                    dwcVar.R = false;
                    dwcVar.f0 = -1;
                    dwcVar.invalidate();
                    return;
                }
                return;
            case 1:
                n7 n7Var = (n7) this.c;
                if (((mwc) this.b).Y == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 2:
                mwc mwcVar2 = (mwc) this.b;
                String str = (String) this.c;
                mwcVar2.k0 = false;
                if (mwcVar2.c == 0) {
                    dwc dwcVar2 = mwcVar2.L;
                    if (dwcVar2 != null) {
                        dwcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    mwcVar2.g0 = str.trim();
                    mwcVar2.h0 = mwcVar2.b().size();
                    dwc dwcVar3 = mwcVar2.L;
                    if (dwcVar3 != null) {
                        dwcVar3.setRevertShown(true);
                        mwcVar2.L.setRebuildNext(true);
                    }
                    mwcVar2.p();
                    dwc dwcVar4 = mwcVar2.L;
                    if (dwcVar4 != null) {
                        dwcVar4.setRebuildNext(false);
                        mwcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    mf4.b("VoiceLive: field: style failed");
                    dwc dwcVar5 = mwcVar2.L;
                    if (dwcVar5 != null) {
                        dwcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((zkc) this.c);
                return;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                yxa yxaVar = (yxa) ((kxc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new gwc(yxaVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                yxa yxaVar2 = (yxa) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (yxaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) yxaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((zkc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(kh6.M0(2131748514, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new tg6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((pl5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                lr7[] lr7VarArr = (lr7[]) this.b;
                lr7VarArr[0].setOnDismissListener(new di8((TLRPC.User) this.c, (byte) 17));
                lr7VarArr[0].dismiss();
                return;
            case 11:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((yzc) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((yzc) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((j0d) this.b).h);
                return;
            case 15:
                l0d l0dVar = (l0d) this.b;
                n0d n0dVar = (n0d) this.c;
                l0dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = l0dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = l0dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, l0dVar.j);
                        EGLSurface eGLSurface2 = n0dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(l0dVar.i, eGLSurface2);
                        }
                        n0dVar.h = EGL14.EGL_NO_SURFACE;
                        if (l0dVar.f.length == 0) {
                            l0dVar.b();
                        }
                    }
                    return;
                } finally {
                    n0dVar.b.release();
                }
            case 16:
                ((glc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                t1d t1dVar = (t1d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!t1dVar.b1 && userFull != null) {
                    t1dVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    t1dVar.d(cardVar);
                    return;
                }
                return;
            case 18:
                w1d w1dVar = (w1d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ozc) {
                    w1dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(2131623990, kh6.M0(2131742672, null), kh6.M0(2131742671, null)).j();
                    }
                }
                w1dVar.finishFragment();
                return;
            case 19:
                c2d c2dVar = (c2d) this.b;
                c2dVar.getClass();
                ((x85) this.c).C();
                c2dVar.a.h3.O(true);
                return;
            case 20:
                c2d c2dVar2 = (c2d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2dVar2.getResourceProvider(), c2dVar2.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131742715, null);
                alertDialog$Builder.a.U = kh6.M0(2131742717, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131742720, null), new v7a(c2dVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ((de[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((m3d) this.b).h);
                return;
            case 23:
                e5d e5dVar = (e5d) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    e5dVar.a.E0(true);
                    return;
                }
                return;
            case 24:
                j5d j5dVar = (j5d) this.b;
                String str2 = (String) this.c;
                j5dVar.d.clear();
                j5dVar.e.clear();
                j5dVar.f = true;
                j5dVar.F(str2, "", true);
                j5dVar.h = str2;
                j5dVar.f();
                j5dVar.E = null;
                return;
            case 25:
                j5d j5dVar2 = (j5d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = j5dVar2.F;
                xi7.s1(WallpapersListActivity.q0(wallpapersListActivity)).k4(tL_contacts_resolvedPeer.users, false);
                xi7.s1(WallpapersListActivity.r0(wallpapersListActivity)).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = j5dVar2.y;
                j5dVar2.y = null;
                j5dVar2.F(str3, "", false);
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
                if (((x6d) this.c).b() == null) {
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
                p6d p6dVar = (p6d) this.b;
                xi7 messagesController = p6dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = (String) this.c;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new de7(messagesController, (byte) 2));
                p6dVar.a.h3.O(true);
                return;
        }
    }
}
