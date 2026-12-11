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
public final class jh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public jh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        qk8 qk8Var;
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
                    SQLiteDatabase sQLiteDatabase = zk7.a0(i4).b;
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
                    lf4.g(e, true);
                    return;
                }
            case 1:
                ((ua) this.c).a(Integer.valueOf(this.b));
                return;
            case 2:
                ((lo1) this.c).a(this.b);
                return;
            case 3:
                int i5 = this.b;
                ms7 ms7Var = (ms7) ((ko0) this.c).c;
                ms7Var.b[i5].z = true;
                ms7Var.u1(i5, true);
                if (i5 == 0) {
                    ms7Var.t1();
                    return;
                }
                return;
            case 4:
                et7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                lt7 lt7Var = (lt7) this.c;
                lt7Var.H = this.b;
                ya yaVar = lt7Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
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
                ((xx7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((v08) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", djc.h(i7).n);
                ((iq5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (qk8Var = photoViewer.f0) != null) {
                    qk8Var.invalidate();
                    am.g3(new jh7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                fl8 fl8Var = (fl8) this.c;
                int i10 = this.b;
                ck8 ck8Var = fl8Var.a;
                TextView textView = ck8Var.e;
                vb vbVar = ck8Var.h;
                RadialProgressView radialProgressView = ck8Var.n;
                TextView textView2 = ck8Var.d;
                textView.setVisibility(8);
                ck8Var.f.setVisibility(8);
                LinearLayout linearLayout = ck8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new el8(fl8Var, (byte) 0));
                }
                if (vbVar.getAlpha() == 1.0f) {
                    vbVar.animate().cancel();
                    vbVar.animate().alpha(0.0f).setDuration(150L).setListener(new el8(fl8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(jh6.M0(2131742308, null));
                                return;
                            }
                        }
                        textView2.setText(jh6.M0(2131742309, null));
                        textView.setText(jh6.M0(2131742307, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new fb7(fl8Var, (byte) 21));
                        return;
                    }
                    textView2.setText(jh6.M0(2131742311, null));
                    return;
                }
                textView2.setText(jh6.M0(2131742310, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131746305, null);
                alertDialog$Builder.a.U = jh6.M0(2131746306, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new ph(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                tz8 tz8Var = (tz8) this.c;
                int i12 = this.b;
                tz8Var.h.f.getNotificationCenter().n(tz8Var.h.f, 110);
                ProfileActivity profileActivity2 = tz8Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(tz8Var.getContext(), tz8Var.h.f.getMessagesController().n4.y2.f);
                } else {
                    li7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                tz8Var.h.f.getNotificationCenter().b(tz8Var.h.f, 110);
                tz8Var.h.f.k4(false, false);
                return;
            case 14:
                p59 p59Var = (p59) this.c;
                int i13 = this.b;
                am.w1(p59Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = p59Var.a;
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
                y99 y99Var = (y99) this.c;
                int i14 = this.b;
                y99Var.W0 = false;
                if (y99Var.X0) {
                    y99Var.y(true);
                    return;
                }
                y99Var.b1 = i14;
                y99Var.E();
                y99Var.t();
                return;
            case 17:
                int i15 = this.b;
                hc6 hc6Var = ((ed9) this.c).e;
                try {
                    if (hc6Var.getLayout().getLineForOffset(i15) == 0) {
                        hc6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 18:
                pm9 pm9Var = (pm9) this.c;
                int i16 = this.b;
                sm9 sm9Var = pm9Var.f;
                if (pm9Var.c && sm9Var.F != null && sm9Var.a != null) {
                    pm9Var.d = true;
                    pm9Var.a.m(false);
                    try {
                        pm9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qm9 qm9Var = sm9Var.F;
                    wl0 wl0Var = sm9Var.a;
                    cq9 cq9Var = ((up9) qm9Var).a;
                    cq9Var.r3(false);
                    cq9Var.q3.R(new zp9(cq9Var, wl0Var, i16), pm9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                vv9 vv9Var = ((lv9) this.c).N;
                if (vv9Var != null && vv9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    vv9Var.s = i;
                    vv9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        ru7.e().k(298, 1, jh6.M0(2131743407, null));
                    } else if (i18 == 2) {
                        ru7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                qia qiaVar = sessionsActivity.a;
                if (qiaVar != null) {
                    qiaVar.f();
                    return;
                }
                return;
            case 22:
                hta htaVar = (hta) this.c;
                int i19 = this.b;
                jta jtaVar = htaVar.a;
                if (htaVar.getUserConfig().o() && jtaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = htaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (htaVar.currentAccount == djc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!jtaVar.g && jtaVar.e()) {
                        jtaVar.c(a);
                        jtaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                zwa zwaVar = (zwa) this.c;
                int i20 = this.b;
                ya yaVar2 = zwaVar.a;
                if (yaVar2 != null) {
                    yaVar2.j1(new ph(zwaVar, i20, (byte) 20));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((o5b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                ru7.f(this.b).k(219, Boolean.FALSE);
                ((sbb) this.c).i();
                return;
            case 26:
                meb mebVar = (meb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = mebVar.g;
                mebVar.u(arrayList3);
                s01 s01Var = mebVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = mebVar.h;
                mebVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                ru7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                bkb bkbVar = (bkb) this.c;
                int i22 = this.b;
                int i23 = bkbVar.c;
                bkbVar.k();
                bkbVar.Y1 = false;
                kgb kgbVar = bkbVar.L1;
                File file = kgbVar.O0;
                if (file != null) {
                    file.delete();
                    kgbVar = bkbVar.L1;
                    kgbVar.O0 = null;
                }
                bkbVar.W(kgbVar, true);
                CharSequence[] charSequenceArr = {bkbVar.d1.getText()};
                if (li7.s1(i23).m5()) {
                    arrayList = rx6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {bkbVar.L1.C0};
                if (li7.s1(i23).m5()) {
                    arrayList2 = rx6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                kgb kgbVar2 = bkbVar.L1;
                if (TextUtils.equals(kgbVar2.C0, charSequenceArr[0]) && rx6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                kgbVar2.k = z;
                bkbVar.L1.C0 = new SpannableString(bkbVar.d1.getText());
                bkbVar.y();
                bkbVar.x();
                kgb kgbVar3 = bkbVar.L1;
                if (kgbVar3 != null && kgbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bkbVar.P1 = i2;
                bkbVar.L1 = (kgb) bkbVar.I1.get(i22);
                bkbVar.N(0, 1);
                bkbVar.M(0, 1);
                bkbVar.e1.b.h3.O(false);
                bkbVar.d1.setText(bkbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                hcc hccVar = (hcc) this.c;
                int i24 = this.b;
                hccVar.U0();
                hccVar.X1 = i24;
                xbc.K0(hccVar.W1);
                hccVar.V0();
                return;
        }
    }

    public jh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
