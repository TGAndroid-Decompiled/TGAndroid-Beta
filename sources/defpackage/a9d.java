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
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class a9d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a9d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        PowerManager.WakeLock wakeLock;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 2:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((mv1) this.c);
                return;
            case 3:
                ebd ebdVar = (ebd) this.b;
                String str = (String) this.c;
                ebdVar.q0 = false;
                if (ebdVar.c == 0) {
                    vad vadVar = ebdVar.R;
                    if (vadVar != null) {
                        vadVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    ebdVar.m0 = str.trim();
                    ebdVar.n0 = ebdVar.a().size();
                    vad vadVar2 = ebdVar.R;
                    if (vadVar2 != null) {
                        vadVar2.setRevertShown(true);
                        ebdVar.R.setRebuildNext(true);
                    }
                    ebdVar.r();
                    vad vadVar3 = ebdVar.R;
                    if (vadVar3 != null) {
                        vadVar3.setRebuildNext(false);
                        ebdVar.R.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    tk4.b("VoiceLive: field: style failed");
                    vad vadVar4 = ebdVar.R;
                    if (vadVar4 != null) {
                        vadVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 4:
                ebd ebdVar2 = (ebd) this.b;
                vad vadVar5 = (vad) this.c;
                if (ebdVar2.c == 0 && ebdVar2.R == vadVar5 && vadVar5.T) {
                    vadVar5.T = false;
                    vadVar5.h0 = -1;
                    vadVar5.invalidate();
                    return;
                }
                return;
            case 5:
                n7 n7Var = (n7) this.c;
                if (((ebd) this.b).e0 == n7Var) {
                    cn.I3(n7Var);
                    return;
                }
                return;
            case 6:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 7:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((dyc) this.c);
                return;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                e6b e6bVar = (e6b) ((ccd) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new a9d(e6bVar, atomicBoolean, (byte) 9), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 9:
                e6b e6bVar2 = (e6b) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (e6bVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) e6bVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 10:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((dyc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 11:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(xo6.M0(2131748415, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new go6(cn.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 12:
                ((ns5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 13:
                oz7[] oz7VarArr = (oz7[]) this.b;
                oz7VarArr[0].setOnDismissListener(new fr8((TLRPC.User) this.c, (byte) 18));
                oz7VarArr[0].dismiss();
                return;
            case 14:
                ((a01) this.b).a((Canvas) this.c);
                return;
            case 15:
                ((sed) this.b).e((Canvas) this.c);
                return;
            case 16:
                ((sed) this.b).f((Canvas) this.c);
                return;
            case 17:
                ((ViewGroup) this.c).removeView(((dfd) this.b).h);
                return;
            case 18:
                ffd ffdVar = (ffd) this.b;
                hfd hfdVar = (hfd) this.c;
                ffdVar.getClass();
                try {
                    EGLDisplay eGLDisplay = ffdVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = ffdVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ffdVar.j);
                        EGLSurface eGLSurface2 = hfdVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(ffdVar.i, eGLSurface2);
                        }
                        hfdVar.h = EGL14.EGL_NO_SURFACE;
                        if (ffdVar.f.length == 0) {
                            ffdVar.b();
                        }
                    }
                    return;
                } finally {
                    hfdVar.b.release();
                }
            case 19:
                ((kyc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 20:
                mgd mgdVar = (mgd) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!mgdVar.e1 && userFull != null) {
                    mgdVar.G1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    mgdVar.d(cardVar);
                    return;
                }
                return;
            case 21:
                pgd pgdVar = (pgd) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ied) {
                    pgdVar.getClass();
                    if (d61.a(eVar)) {
                        d61.b0(eVar).I(2131623990, xo6.M0(2131742528, null), xo6.M0(2131742527, null)).j();
                    }
                }
                pgdVar.finishFragment();
                return;
            case 22:
                wgd wgdVar = (wgd) this.b;
                wgdVar.getClass();
                ((pf5) this.c).C();
                wgdVar.a.j3.O(true);
                return;
            case 23:
                wgd wgdVar2 = (wgd) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wgdVar2.getResourceProvider(), wgdVar2.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131742571, null);
                alertDialog$Builder.a.X = xo6.M0(2131742573, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131742576, null), new sgd(wgdVar2, (c) this.c, (byte) 1));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 24:
                ((ef[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 25:
                ((ViewGroup) this.c).removeView(((gid) this.b).h);
                return;
            case 26:
                xjd xjdVar = (xjd) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    xjdVar.a.M0(true);
                    return;
                }
                return;
            case 27:
                ckd ckdVar = (ckd) this.b;
                String str2 = (String) this.c;
                ckdVar.d.clear();
                ckdVar.e.clear();
                ckdVar.f = true;
                ckdVar.F(str2, "", true);
                ckdVar.h = str2;
                ckdVar.f();
                ckdVar.H = null;
                return;
            case 28:
                ckd ckdVar2 = (ckd) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = ckdVar2.I;
                pq7.v1(WallpapersListActivity.y0(wallpapersListActivity)).o4(tL_contacts_resolvedPeer.users, false);
                pq7.v1(WallpapersListActivity.z0(wallpapersListActivity)).h4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = ckdVar2.y;
                ckdVar2.y = null;
                ckdVar2.F(str3, "", false);
                return;
            default:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i2 = iArr2[0];
                if (i2 != 0) {
                    connectionsManager.cancelRequest(i2, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
        }
    }
}
