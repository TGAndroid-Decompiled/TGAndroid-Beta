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
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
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
public final class ki7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public ki7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ul8 ul8Var;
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
                int i4 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = am7.a0(i4).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (tL_webBrowserSettings != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast.requery();
                            executeFast.bindTlObject(1, tL_webBrowserSettings);
                            executeFast.step();
                            executeFast.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 2:
                ((ko1) this.c).a(this.b);
                return;
            case 3:
                int i5 = this.b;
                nt7 nt7Var = (nt7) ((ko0) this.c).c;
                nt7Var.b[i5].z = true;
                nt7Var.t1(i5, true);
                if (i5 == 0) {
                    nt7Var.s1();
                    return;
                }
                return;
            case 4:
                fu7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                mu7 mu7Var = (mu7) this.c;
                mu7Var.H = this.b;
                za zaVar = mu7Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 7:
                ((yy7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((b28) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", glc.h(i7).n);
                ((gr5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (ul8Var = photoViewer.f0) != null) {
                    ul8Var.invalidate();
                    bm.g3(new ki7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                jm8 jm8Var = (jm8) this.c;
                int i10 = this.b;
                gl8 gl8Var = jm8Var.a;
                TextView textView = gl8Var.e;
                wb wbVar = gl8Var.h;
                RadialProgressView radialProgressView = gl8Var.n;
                TextView textView2 = gl8Var.d;
                textView.setVisibility(8);
                gl8Var.f.setVisibility(8);
                LinearLayout linearLayout = gl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new im8(jm8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new im8(jm8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ii6.M0(2131742288, null));
                                return;
                            }
                        }
                        textView2.setText(ii6.M0(2131742289, null));
                        textView.setText(ii6.M0(2131742287, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ec7(jm8Var, (byte) 21));
                        return;
                    }
                    textView2.setText(ii6.M0(2131742291, null));
                    return;
                }
                textView2.setText(ii6.M0(2131742290, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131746289, null);
                alertDialog$Builder.a.U = ii6.M0(2131746290, null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new qh(profileActivity, i11, (byte) 18));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                y09 y09Var = (y09) this.c;
                int i12 = this.b;
                y09Var.h.f.getNotificationCenter().n(y09Var.h.f, 110);
                ProfileActivity profileActivity2 = y09Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(y09Var.getContext(), y09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    mj7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                y09Var.h.f.getNotificationCenter().b(y09Var.h.f, 110);
                y09Var.h.f.k4(false, false);
                return;
            case 14:
                u69 u69Var = (u69) this.c;
                int i13 = this.b;
                bm.w1(u69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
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
                db9 db9Var = (db9) this.c;
                int i14 = this.b;
                db9Var.W0 = false;
                if (db9Var.X0) {
                    db9Var.y(true);
                    return;
                }
                db9Var.b1 = i14;
                db9Var.E();
                db9Var.t();
                return;
            case 17:
                int i15 = this.b;
                gd6 gd6Var = ((ke9) this.c).e;
                try {
                    if (gd6Var.getLayout().getLineForOffset(i15) == 0) {
                        gd6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 18:
                yn9 yn9Var = (yn9) this.c;
                int i16 = this.b;
                bo9 bo9Var = yn9Var.f;
                if (yn9Var.c && bo9Var.F != null && bo9Var.a != null) {
                    yn9Var.d = true;
                    yn9Var.a.n(false);
                    try {
                        yn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zn9 zn9Var = bo9Var.F;
                    wl0 wl0Var = bo9Var.a;
                    kr9 kr9Var = ((cr9) zn9Var).a;
                    kr9Var.r3(false);
                    kr9Var.q3.K(new hr9(kr9Var, wl0Var, i16), yn9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                gx9 gx9Var = ((ww9) this.c).N;
                if (gx9Var != null && gx9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    gx9Var.s = i;
                    gx9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        sv7.e().k(298, 1, ii6.M0(2131743391, null));
                    } else if (i18 == 2) {
                        sv7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                eka ekaVar = sessionsActivity.a;
                if (ekaVar != null) {
                    ekaVar.f();
                    return;
                }
                return;
            case 22:
                tua tuaVar = (tua) this.c;
                int i19 = this.b;
                vua vuaVar = tuaVar.a;
                if (tuaVar.getUserConfig().o() && vuaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = tuaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (tuaVar.currentAccount == glc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!vuaVar.g && vuaVar.e()) {
                        vuaVar.c(a);
                        vuaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                mya myaVar = (mya) this.c;
                int i20 = this.b;
                za zaVar2 = myaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(myaVar, i20, (byte) 19));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((e7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                sv7.f(this.b).k(219, Boolean.FALSE);
                ((jdb) this.c).i();
                return;
            case 26:
                cgb cgbVar = (cgb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = cgbVar.g;
                cgbVar.u(arrayList3);
                s01 s01Var = cgbVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = cgbVar.h;
                cgbVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                sv7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                xlb xlbVar = (xlb) this.c;
                int i22 = this.b;
                int i23 = xlbVar.c;
                xlbVar.k();
                xlbVar.Y1 = false;
                gib gibVar = xlbVar.L1;
                File file = gibVar.O0;
                if (file != null) {
                    file.delete();
                    gibVar = xlbVar.L1;
                    gibVar.O0 = null;
                }
                xlbVar.W(gibVar, true);
                CharSequence[] charSequenceArr = {xlbVar.d1.getText()};
                if (mj7.s1(i23).m5()) {
                    arrayList = qy6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {xlbVar.L1.C0};
                if (mj7.s1(i23).m5()) {
                    arrayList2 = qy6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                gib gibVar2 = xlbVar.L1;
                if (TextUtils.equals(gibVar2.C0, charSequenceArr[0]) && qy6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                gibVar2.k = z;
                xlbVar.L1.C0 = new SpannableString(xlbVar.d1.getText());
                xlbVar.y();
                xlbVar.x();
                gib gibVar3 = xlbVar.L1;
                if (gibVar3 != null && gibVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                xlbVar.P1 = i2;
                xlbVar.L1 = (gib) xlbVar.I1.get(i22);
                xlbVar.N(0, 1);
                xlbVar.M(0, 1);
                xlbVar.e1.b.h3.O(false);
                xlbVar.d1.setText(xlbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                jec jecVar = (jec) this.c;
                int i24 = this.b;
                jecVar.U0();
                jecVar.X1 = i24;
                zdc.K0(jecVar.W1);
                jecVar.V0();
                return;
        }
    }

    public ki7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
