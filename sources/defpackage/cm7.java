package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class cm7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public cm7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        mn8 mn8Var;
        String str;
        long A;
        int i;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        int i3 = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((go1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                su7 su7Var = (su7) ((io0) this.c).c;
                su7Var.b[i4].A = true;
                su7Var.r1(i4, true);
                if (i4 == 0) {
                    su7Var.q1();
                    return;
                }
                return;
            case 3:
                kv7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                rv7 rv7Var = (rv7) this.c;
                rv7Var.H = this.b;
                za zaVar = rv7Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i5);
                return;
            case 6:
                ((e08) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((q38) this.c).B0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", znc.h(i6).n);
                ((tr5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (mn8Var = photoViewer.f0) != null) {
                    mn8Var.invalidate();
                    bm.h3(new cm7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                bo8 bo8Var = (bo8) this.c;
                int i9 = this.b;
                ym8 ym8Var = bo8Var.a;
                TextView textView = ym8Var.e;
                wb wbVar = ym8Var.h;
                RadialProgressView radialProgressView = ym8Var.n;
                TextView textView2 = ym8Var.d;
                textView.setVisibility(8);
                ym8Var.f.setVisibility(8);
                LinearLayout linearLayout = ym8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ao8(bo8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ao8(bo8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(wi6.M0(2131742205, null));
                                return;
                            }
                        }
                        textView2.setText(wi6.M0(2131742206, null));
                        textView.setText(wi6.M0(2131742204, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new v17(bo8Var, (byte) 22));
                        return;
                    }
                    textView2.setText(wi6.M0(2131742208, null));
                    return;
                }
                textView2.setText(wi6.M0(2131742207, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.g7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131746239, null);
                alertDialog$Builder.a.U = wi6.M0(2131746240, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new qh(profileActivity, i10, (byte) 17));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                m29 m29Var = (m29) this.c;
                int i11 = this.b;
                m29Var.h.e.getNotificationCenter().n(m29Var.h.e, 110);
                ProfileActivity profileActivity2 = m29Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().y4(0L, "PREMIUM_GRACE");
                    s11.u(m29Var.getContext(), m29Var.h.e.getMessagesController().n4.D2.f);
                } else {
                    pk7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.y4(0L, str);
                }
                m29Var.h.e.getNotificationCenter().b(m29Var.h.e, 110);
                m29Var.h.e.m4(false, false);
                return;
            case 13:
                u59 u59Var = (u59) this.c;
                int i12 = this.b;
                u59Var.getClass();
                MediaController y = MediaController.y();
                fc7 fc7Var = y.v0;
                if (fc7Var == null) {
                    A = -1;
                } else {
                    A = y.A(fc7Var);
                }
                ReentrantLock reentrantLock = u59Var.a;
                reentrantLock.lock();
                try {
                    if (u59Var.h == i12 && A >= 0) {
                        u59Var.i = A / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                q89 q89Var = (q89) this.c;
                int i13 = this.b;
                bm.x1(q89Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
                    if (i3 < editTextBoldCursorArr.length) {
                        if (i3 != 0 && ((i13 != 3 || i3 != 4) && ((i13 != 2 || (i3 != 4 && i3 != 1)) && (i13 != 1 || (i3 != 1 && i3 != 2 && i3 != 3))))) {
                            editTextBoldCursorArr[i3].setText((CharSequence) null);
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 16:
                bd9 bd9Var = (bd9) this.c;
                int i14 = this.b;
                bd9Var.U0 = false;
                if (bd9Var.V0) {
                    bd9Var.y(true);
                    return;
                }
                bd9Var.Z0 = i14;
                bd9Var.E();
                bd9Var.t();
                return;
            case 17:
                int i15 = this.b;
                ud6 ud6Var = ((hg9) this.c).e;
                try {
                    if (ud6Var.getLayout().getLineForOffset(i15) == 0) {
                        ud6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 18:
                vp9 vp9Var = (vp9) this.c;
                int i16 = this.b;
                yp9 yp9Var = vp9Var.f;
                if (vp9Var.c && yp9Var.F != null && yp9Var.a != null) {
                    vp9Var.d = true;
                    vp9Var.a.m(false);
                    try {
                        vp9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    wp9 wp9Var = yp9Var.F;
                    vl0 vl0Var = yp9Var.a;
                    ht9 ht9Var = ((zs9) wp9Var).a;
                    ht9Var.s3(false);
                    ht9Var.p3.d0(new et9(ht9Var, vl0Var, i16), vp9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                dz9 dz9Var = ((ty9) this.c).N;
                if (dz9Var != null && dz9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    dz9Var.s = i;
                    dz9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        xw7.e().k(301, 1, wi6.M0(2131743310, null));
                    } else if (i18 == 2) {
                        xw7.f(k5Var.a).k(320, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                dma dmaVar = sessionsActivity.a;
                if (dmaVar != null) {
                    dmaVar.f();
                    return;
                }
                return;
            case 22:
                swa swaVar = (swa) this.c;
                int i19 = this.b;
                if (swaVar.getUserConfig().o()) {
                    if (swaVar.O.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        TL_account.inputSimBindDiagnosticEvent j = swaVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (swaVar.currentAccount == znc.t0 && !swaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        swaVar.O.a(j);
                    }
                    if (swaVar.x && i19 >= 0) {
                        boolean r = swaVar.r();
                        boolean z3 = swaVar.a;
                        if (r) {
                            if (z3 || swaVar.p()) {
                                z2 = true;
                            }
                            swaVar.d("resume", z2);
                            return;
                        } else if (!z3 && !swaVar.p()) {
                            swaVar.y();
                            return;
                        } else {
                            swaVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                m0b m0bVar = (m0b) this.c;
                int i20 = this.b;
                za zaVar2 = m0bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qh(m0bVar, i20, (byte) 18));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((a9b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                xw7.f(this.b).k(222, Boolean.FALSE);
                ((gfb) this.c).i();
                return;
            case 26:
                yhb yhbVar = (yhb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = yhbVar.g;
                yhbVar.u(arrayList3);
                p01 p01Var = yhbVar.J;
                Collections.sort(arrayList3, p01Var);
                ArrayList arrayList4 = yhbVar.h;
                yhbVar.u(arrayList4);
                Collections.sort(arrayList4, p01Var);
                xw7.f(i21).k(333, new Object[0]);
                return;
            case 27:
                xnb xnbVar = (xnb) this.c;
                int i22 = this.b;
                int i23 = xnbVar.c;
                xnbVar.k();
                xnbVar.Y1 = false;
                hkb hkbVar = xnbVar.L1;
                File file = hkbVar.O0;
                if (file != null) {
                    file.delete();
                    hkbVar = xnbVar.L1;
                    hkbVar.O0 = null;
                }
                xnbVar.W(hkbVar, true);
                CharSequence[] charSequenceArr = {xnbVar.d1.getText()};
                if (pk7.u1(i23).o5()) {
                    arrayList = uz6.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {xnbVar.L1.C0};
                if (pk7.u1(i23).o5()) {
                    arrayList2 = uz6.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                hkb hkbVar2 = xnbVar.L1;
                if (TextUtils.equals(hkbVar2.C0, charSequenceArr[0]) && uz6.N(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                hkbVar2.k = z;
                xnbVar.L1.C0 = new SpannableString(xnbVar.d1.getText());
                xnbVar.y();
                xnbVar.x();
                hkb hkbVar3 = xnbVar.L1;
                if (hkbVar3 != null && hkbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                xnbVar.P1 = i2;
                xnbVar.L1 = (hkb) xnbVar.I1.get(i22);
                xnbVar.N(0, 1);
                xnbVar.M(0, 1);
                xnbVar.e1.b.g3.O(false);
                xnbVar.d1.setText(xnbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ahc ahcVar = (ahc) this.c;
                int i24 = this.b;
                ahcVar.V0();
                ahcVar.X1 = i24;
                qgc.L0(ahcVar.W1);
                ahcVar.W0();
                return;
        }
    }

    public cm7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
