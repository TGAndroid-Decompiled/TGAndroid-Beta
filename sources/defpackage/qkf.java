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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class qkf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qkf(Object obj, Object obj2, byte b) {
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
                ykf ykfVar = (ykf) this.b;
                nkf nkfVar = (nkf) this.c;
                if (ykfVar.c == 0 && ykfVar.R == nkfVar && nkfVar.T) {
                    nkfVar.T = false;
                    nkfVar.h0 = -1;
                    nkfVar.invalidate();
                    return;
                }
                return;
            case 1:
                l7 l7Var = (l7) this.c;
                if (((ykf) this.b).e0 == l7Var) {
                    nm.J3(l7Var);
                    return;
                }
                return;
            case 2:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 3:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((w7f) this.c);
                return;
            case 4:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                ck9 ck9Var = (ck9) ((wlf) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new qkf(ck9Var, atomicBoolean, (byte) 5), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 5:
                ck9 ck9Var2 = (ck9) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (ck9Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) ck9Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 6:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((w7f) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 7:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ki6.M0(2131748418, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new th6(nm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 8:
                ((pm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 9:
                wrf wrfVar = new wrf();
                wrfVar.v0((TL_wallet.nftItem) this.c);
                ((cof) this.b).presentFragment(wrfVar);
                return;
            case 10:
                fs7[] fs7VarArr = (fs7[]) this.b;
                fs7VarArr[0].setOnDismissListener(new ri8((qzc) this.c, (byte) 18));
                fs7VarArr[0].dismiss();
                return;
            case 11:
                ((vy0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((lof) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((lof) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((wof) this.b).h);
                return;
            case 15:
                yof yofVar = (yof) this.b;
                apf apfVar = (apf) this.c;
                yofVar.getClass();
                try {
                    EGLDisplay eGLDisplay = yofVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = yofVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, yofVar.j);
                        EGLSurface eGLSurface2 = apfVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(yofVar.i, eGLSurface2);
                        }
                        apfVar.h = EGL14.EGL_NO_SURFACE;
                        if (yofVar.f.length == 0) {
                            yofVar.b();
                        }
                    }
                    return;
                } finally {
                    apfVar.b.release();
                }
            case 16:
                ((d8f) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                hqf hqfVar = (hqf) this.b;
                rzc rzcVar = (rzc) this.c;
                if (!hqfVar.e1 && rzcVar != null) {
                    hqfVar.G1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = rzcVar.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    hqfVar.d(cardVar);
                    return;
                }
                return;
            case 18:
                lqf lqfVar = (lqf) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof cof) {
                    lqfVar.getClass();
                    if (u41.a(eVar)) {
                        u41.b0(eVar).I(2131623990, ki6.M0(2131742531, null), ki6.M0(2131742530, null)).j();
                    }
                }
                lqfVar.finishFragment();
                return;
            case 19:
                sqf sqfVar = (sqf) this.b;
                sqfVar.getClass();
                ((db5) this.c).C();
                sqfVar.a.j3.O(true);
                return;
            case 20:
                sqf sqfVar2 = (sqf) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar2.getResourceProvider(), sqfVar2.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131742574, null);
                alertDialog$Builder.a.X = ki6.M0(2131742576, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131742579, null), new vhf(sqfVar2, (c) this.c, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ((ze[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((asf) this.b).h);
                return;
            case 23:
                otf otfVar = (otf) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    otfVar.a.M0(true);
                    return;
                }
                return;
            case 24:
                ttf ttfVar = (ttf) this.b;
                String str = (String) this.c;
                ttfVar.d.clear();
                ttfVar.e.clear();
                ttfVar.f = true;
                ttfVar.F(str, "", true);
                ttfVar.h = str;
                ttfVar.f();
                ttfVar.H = null;
                return;
            case 25:
                ttf ttfVar2 = (ttf) this.b;
                l7d l7dVar = (l7d) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = ttfVar2.I;
                gj7.w1(WallpapersListActivity.y0(wallpapersListActivity)).q4(l7dVar.users, false);
                gj7.w1(WallpapersListActivity.z0(wallpapersListActivity)).j4(l7dVar.chats, false);
                wallpapersListActivity.getMessagesStorage().r1(l7dVar.users, l7dVar.chats, true, true);
                String str2 = ttfVar2.y;
                ttfVar2.y = null;
                ttfVar2.F(str2, "", false);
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
                ((fv) this.b).j0.a((Integer) this.c);
                return;
            case 28:
                a8 a8Var = (a8) this.b;
                if (((hvf) this.c).b() == null) {
                    z = false;
                }
                a8Var.setEnabled(z);
                ViewPropertyAnimator animate = a8Var.animate();
                if (a8Var.isEnabled()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f);
                return;
            default:
                yuf yufVar = (yuf) this.b;
                gj7 messagesController = yufVar.getMessagesController();
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.url = (String) this.c;
                tLMethod.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(tLMethod, new le7(messagesController, (byte) 2));
                yufVar.a.j3.O(true);
                return;
        }
    }
}
