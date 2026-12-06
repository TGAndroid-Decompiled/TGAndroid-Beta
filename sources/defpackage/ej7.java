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
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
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
public final class ej7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public ej7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        sj8 sj8Var;
        String str;
        int i;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((ua) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((jo1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                rr7 rr7Var = (rr7) ((eo0) this.c).c;
                rr7Var.b[i4].z = true;
                rr7Var.q1(i4, true);
                if (i4 == 0) {
                    rr7Var.p1();
                    return;
                }
                return;
            case 3:
                ks7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                ss7 ss7Var = (ss7) this.c;
                ss7Var.H = this.b;
                ya yaVar = ss7Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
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
                ((fx7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((b08) this.c).A0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", uic.h(i6).n);
                ((fp5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i8 = i7 + 1;
                if (i8 < 6 && (sj8Var = photoViewer.f0) != null) {
                    sj8Var.invalidate();
                    ul.f3(new ej7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                ik8 ik8Var = (ik8) this.c;
                int i9 = this.b;
                fj8 fj8Var = ik8Var.a;
                TextView textView = fj8Var.e;
                vb vbVar = fj8Var.h;
                RadialProgressView radialProgressView = fj8Var.n;
                TextView textView2 = fj8Var.d;
                textView.setVisibility(8);
                fj8Var.f.setVisibility(8);
                LinearLayout linearLayout = fj8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new hk8(ik8Var, (byte) 0));
                }
                if (vbVar.getAlpha() == 1.0f) {
                    vbVar.animate().cancel();
                    vbVar.animate().alpha(0.0f).setDuration(150L).setListener(new hk8(ik8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(fg6.M0(2131742331, null));
                                return;
                            }
                        }
                        textView2.setText(fg6.M0(2131742332, null));
                        textView.setText(fg6.M0(2131742330, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new os7(ik8Var, (byte) 18));
                        return;
                    }
                    textView2.setText(fg6.M0(2131742334, null));
                    return;
                }
                textView2.setText(fg6.M0(2131742333, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131746322, null);
                alertDialog$Builder.a.U = fg6.M0(2131746323, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new kh(profileActivity, i10, (byte) 19));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                uy8 uy8Var = (uy8) this.c;
                int i11 = this.b;
                uy8Var.h.f.getNotificationCenter().n(uy8Var.h.f, 110);
                ProfileActivity profileActivity2 = uy8Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    q11.u(uy8Var.getContext(), uy8Var.h.f.getMessagesController().n4.z2.f);
                } else {
                    qh7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                uy8Var.h.f.getNotificationCenter().b(uy8Var.h.f, 110);
                uy8Var.h.f.j4(false, false);
                return;
            case 13:
                q49 q49Var = (q49) this.c;
                int i12 = this.b;
                ul.v1(q49Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q49Var.a;
                    if (i3 < editTextBoldCursorArr.length) {
                        if (i3 != 0 && ((i12 != 3 || i3 != 4) && ((i12 != 2 || (i3 != 4 && i3 != 1)) && (i12 != 1 || (i3 != 1 && i3 != 2 && i3 != 3))))) {
                            editTextBoldCursorArr[i3].setText((CharSequence) null);
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
                break;
            case 14:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 15:
                c99 c99Var = (c99) this.c;
                int i13 = this.b;
                c99Var.W0 = false;
                if (c99Var.X0) {
                    c99Var.y(true);
                    return;
                }
                c99Var.b1 = i13;
                c99Var.E();
                c99Var.t();
                return;
            case 16:
                int i14 = this.b;
                db6 db6Var = ((ic9) this.c).e;
                try {
                    if (db6Var.getLayout().getLineForOffset(i14) == 0) {
                        db6Var.getEditableText().insert(i14, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 17:
                em9 em9Var = (em9) this.c;
                int i15 = this.b;
                hm9 hm9Var = em9Var.f;
                if (em9Var.c && hm9Var.F != null && hm9Var.a != null) {
                    em9Var.d = true;
                    em9Var.a.m(false);
                    try {
                        em9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    fm9 fm9Var = hm9Var.F;
                    ql0 ql0Var = hm9Var.a;
                    op9 op9Var = ((gp9) fm9Var).a;
                    op9Var.r3(false);
                    op9Var.q3.L(new lp9(op9Var, ql0Var, i15), em9Var);
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                jv9 jv9Var = ((zu9) this.c).N;
                if (jv9Var != null && jv9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    jv9Var.s = i;
                    jv9Var.v();
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        yt7.e().k(298, 1, fg6.M0(2131743430, null));
                    } else if (i17 == 2) {
                        yt7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                cia ciaVar = sessionsActivity.a;
                if (ciaVar != null) {
                    ciaVar.f();
                    return;
                }
                return;
            case 21:
                rsa rsaVar = (rsa) this.c;
                int i18 = this.b;
                tsa tsaVar = rsaVar.a;
                if (rsaVar.getUserConfig().o() && tsaVar.e()) {
                    if (i18 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = rsaVar.a(str2);
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (rsaVar.currentAccount == uic.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!tsaVar.g && tsaVar.e()) {
                        tsaVar.c(a);
                        tsaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                jwa jwaVar = (jwa) this.c;
                int i19 = this.b;
                ya yaVar2 = jwaVar.a;
                if (yaVar2 != null) {
                    yaVar2.j1(new kh(jwaVar, i19, (byte) 20));
                    return;
                }
                return;
            case 23:
                ConnectionsManager.getInstance(((x4b) this.c).a).cancelRequest(this.b, true);
                return;
            case 24:
                yt7.f(this.b).k(219, Boolean.FALSE);
                ((bbb) this.c).i();
                return;
            case 25:
                vdb vdbVar = (vdb) this.c;
                int i20 = this.b;
                ArrayList arrayList3 = vdbVar.g;
                vdbVar.u(arrayList3);
                n01 n01Var = vdbVar.J;
                Collections.sort(arrayList3, n01Var);
                ArrayList arrayList4 = vdbVar.h;
                vdbVar.u(arrayList4);
                Collections.sort(arrayList4, n01Var);
                yt7.f(i20).k(330, new Object[0]);
                return;
            case 26:
                kjb kjbVar = (kjb) this.c;
                int i21 = this.b;
                int i22 = kjbVar.c;
                kjbVar.k();
                kjbVar.Y1 = false;
                ufb ufbVar = kjbVar.L1;
                File file = ufbVar.O0;
                if (file != null) {
                    file.delete();
                    ufbVar = kjbVar.L1;
                    ufbVar.O0 = null;
                }
                kjbVar.W(ufbVar, true);
                CharSequence[] charSequenceArr = {kjbVar.d1.getText()};
                if (qh7.s1(i22).m5()) {
                    arrayList = yw6.d0(i22).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {kjbVar.L1.C0};
                if (qh7.s1(i22).m5()) {
                    arrayList2 = yw6.d0(i22).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                ufb ufbVar2 = kjbVar.L1;
                if (TextUtils.equals(ufbVar2.C0, charSequenceArr[0]) && yw6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                ufbVar2.k = z;
                kjbVar.L1.C0 = new SpannableString(kjbVar.d1.getText());
                kjbVar.y();
                kjbVar.x();
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null && ufbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                kjbVar.P1 = i2;
                kjbVar.L1 = (ufb) kjbVar.I1.get(i21);
                kjbVar.N(0, 1);
                kjbVar.M(0, 1);
                kjbVar.e1.b.h3.O(false);
                kjbVar.d1.setText(kjbVar.L1.C0);
                return;
            case 27:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 28:
                tbc tbcVar = (tbc) this.c;
                int i23 = this.b;
                tbcVar.U0();
                tbcVar.X1 = i23;
                jbc.K0(tbcVar.W1);
                tbcVar.V0();
                return;
            default:
                Utilities.u(this.b + 1, (mkc[]) this.c);
                return;
        }
    }

    public ej7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
