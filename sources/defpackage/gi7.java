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
public final class gi7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public gi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ql8 ql8Var;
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
                    SQLiteDatabase sQLiteDatabase = wl7.a0(i4).b;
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
                    zf4.g(e, true);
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
                jt7 jt7Var = (jt7) ((ko0) this.c).c;
                jt7Var.b[i5].z = true;
                jt7Var.t1(i5, true);
                if (i5 == 0) {
                    jt7Var.s1();
                    return;
                }
                return;
            case 4:
                bu7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                iu7 iu7Var = (iu7) this.c;
                iu7Var.H = this.b;
                za zaVar = iu7Var.a;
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
                ((uy7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((x18) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wkc.h(i7).n);
                ((dr5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (ql8Var = photoViewer.f0) != null) {
                    ql8Var.invalidate();
                    bm.g3(new gi7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                fm8 fm8Var = (fm8) this.c;
                int i10 = this.b;
                cl8 cl8Var = fm8Var.a;
                TextView textView = cl8Var.e;
                wb wbVar = cl8Var.h;
                RadialProgressView radialProgressView = cl8Var.n;
                TextView textView2 = cl8Var.d;
                textView.setVisibility(8);
                cl8Var.f.setVisibility(8);
                LinearLayout linearLayout = cl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new em8(fm8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new em8(fm8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(fi6.M0(2131742288, null));
                                return;
                            }
                        }
                        textView2.setText(fi6.M0(2131742289, null));
                        textView.setText(fi6.M0(2131742287, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new zb7(fm8Var, (byte) 21));
                        return;
                    }
                    textView2.setText(fi6.M0(2131742291, null));
                    return;
                }
                textView2.setText(fi6.M0(2131742290, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131746289, null);
                alertDialog$Builder.a.U = fi6.M0(2131746290, null);
                alertDialog$Builder.j(fi6.M0(2131751557, null), new qh(profileActivity, i11, (byte) 18));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                u09 u09Var = (u09) this.c;
                int i12 = this.b;
                u09Var.h.f.getNotificationCenter().n(u09Var.h.f, 110);
                ProfileActivity profileActivity2 = u09Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(u09Var.getContext(), u09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    ij7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                u09Var.h.f.getNotificationCenter().b(u09Var.h.f, 110);
                u09Var.h.f.k4(false, false);
                return;
            case 14:
                q69 q69Var = (q69) this.c;
                int i13 = this.b;
                bm.w1(q69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = q69Var.a;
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
                za9 za9Var = (za9) this.c;
                int i14 = this.b;
                za9Var.W0 = false;
                if (za9Var.X0) {
                    za9Var.y(true);
                    return;
                }
                za9Var.b1 = i14;
                za9Var.E();
                za9Var.t();
                return;
            case 17:
                int i15 = this.b;
                dd6 dd6Var = ((ge9) this.c).e;
                try {
                    if (dd6Var.getLayout().getLineForOffset(i15) == 0) {
                        dd6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 18:
                un9 un9Var = (un9) this.c;
                int i16 = this.b;
                xn9 xn9Var = un9Var.f;
                if (un9Var.c && xn9Var.F != null && xn9Var.a != null) {
                    un9Var.d = true;
                    un9Var.a.n(false);
                    try {
                        un9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    vn9 vn9Var = xn9Var.F;
                    wl0 wl0Var = xn9Var.a;
                    gr9 gr9Var = ((yq9) vn9Var).a;
                    gr9Var.r3(false);
                    gr9Var.q3.K(new dr9(gr9Var, wl0Var, i16), un9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                cx9 cx9Var = ((sw9) this.c).N;
                if (cx9Var != null && cx9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    cx9Var.s = i;
                    cx9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        ov7.e().k(298, 1, fi6.M0(2131743391, null));
                    } else if (i18 == 2) {
                        ov7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                aka akaVar = sessionsActivity.a;
                if (akaVar != null) {
                    akaVar.f();
                    return;
                }
                return;
            case 22:
                pua puaVar = (pua) this.c;
                int i19 = this.b;
                rua ruaVar = puaVar.a;
                if (puaVar.getUserConfig().o() && ruaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = puaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (puaVar.currentAccount == wkc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!ruaVar.g && ruaVar.e()) {
                        ruaVar.c(a);
                        ruaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                iya iyaVar = (iya) this.c;
                int i20 = this.b;
                za zaVar2 = iyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(iyaVar, i20, (byte) 19));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((a7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                ov7.f(this.b).k(219, Boolean.FALSE);
                ((fdb) this.c).i();
                return;
            case 26:
                yfb yfbVar = (yfb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = yfbVar.g;
                yfbVar.u(arrayList3);
                s01 s01Var = yfbVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = yfbVar.h;
                yfbVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                ov7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                nlb nlbVar = (nlb) this.c;
                int i22 = this.b;
                int i23 = nlbVar.c;
                nlbVar.k();
                nlbVar.Y1 = false;
                whb whbVar = nlbVar.L1;
                File file = whbVar.O0;
                if (file != null) {
                    file.delete();
                    whbVar = nlbVar.L1;
                    whbVar.O0 = null;
                }
                nlbVar.W(whbVar, true);
                CharSequence[] charSequenceArr = {nlbVar.d1.getText()};
                if (ij7.s1(i23).m5()) {
                    arrayList = my6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {nlbVar.L1.C0};
                if (ij7.s1(i23).m5()) {
                    arrayList2 = my6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                whb whbVar2 = nlbVar.L1;
                if (TextUtils.equals(whbVar2.C0, charSequenceArr[0]) && my6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                whbVar2.k = z;
                nlbVar.L1.C0 = new SpannableString(nlbVar.d1.getText());
                nlbVar.y();
                nlbVar.x();
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null && whbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                nlbVar.P1 = i2;
                nlbVar.L1 = (whb) nlbVar.I1.get(i22);
                nlbVar.N(0, 1);
                nlbVar.M(0, 1);
                nlbVar.e1.b.h3.O(false);
                nlbVar.d1.setText(nlbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                aec aecVar = (aec) this.c;
                int i24 = this.b;
                aecVar.U0();
                aecVar.X1 = i24;
                qdc.K0(aecVar.W1);
                aecVar.V0();
                return;
        }
    }

    public gi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
