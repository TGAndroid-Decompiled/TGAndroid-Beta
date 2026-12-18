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
public final class do7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public do7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ls8 ls8Var;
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
                    SQLiteDatabase sQLiteDatabase = sr7.a0(i4).b;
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
                    pj4.g(e, true);
                    return;
                }
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 2:
                ((fp1) this.c).a(this.b);
                return;
            case 3:
                int i5 = this.b;
                pz7 pz7Var = (pz7) ((ap0) this.c).c;
                pz7Var.b[i5].z = true;
                pz7Var.A1(i5, true);
                if (i5 == 0) {
                    pz7Var.z1();
                    return;
                }
                return;
            case 4:
                h08.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                o08 o08Var = (o08) this.c;
                o08Var.K = this.b;
                za zaVar = o08Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    return;
                }
                return;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 7:
                ((b58) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((o88) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i7).n);
                ((aw5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i9 = i8 + 1;
                if (i9 < 6 && (ls8Var = photoViewer.i0) != null) {
                    ls8Var.invalidate();
                    cm.g3(new do7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                at8 at8Var = (at8) this.c;
                int i10 = this.b;
                yr8 yr8Var = at8Var.a;
                TextView textView = yr8Var.e;
                wb wbVar = yr8Var.h;
                RadialProgressView radialProgressView = yr8Var.n;
                TextView textView2 = yr8Var.d;
                textView.setVisibility(8);
                yr8Var.f.setVisibility(8);
                LinearLayout linearLayout = yr8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new zs8(at8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new zs8(at8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(on6.M0(2131742250, null));
                                return;
                            }
                        }
                        textView2.setText(on6.M0(2131742251, null));
                        textView.setText(on6.M0(2131742249, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new k67(at8Var, (byte) 22));
                        return;
                    }
                    textView2.setText(on6.M0(2131742253, null));
                    return;
                }
                textView2.setText(on6.M0(2131742252, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.v7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131746253, null);
                alertDialog$Builder.a.X = on6.M0(2131746254, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new rh(profileActivity, i11, (byte) 21));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                r79 r79Var = (r79) this.c;
                int i12 = this.b;
                r79Var.h.f.getNotificationCenter().n(r79Var.h.f, 110);
                ProfileActivity profileActivity2 = r79Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    l21.u(r79Var.getContext(), r79Var.h.f.getMessagesController().q4.y2.f);
                } else {
                    ep7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                r79Var.h.f.getNotificationCenter().b(r79Var.h.f, 110);
                r79Var.h.f.r4(false, false);
                return;
            case 14:
                od9 od9Var = (od9) this.c;
                int i13 = this.b;
                cm.w1(od9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = od9Var.a;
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
                ai9 ai9Var = (ai9) this.c;
                int i14 = this.b;
                ai9Var.X0 = false;
                if (ai9Var.Y0) {
                    ai9Var.y(true);
                    return;
                }
                ai9Var.c1 = i14;
                ai9Var.E();
                ai9Var.t();
                return;
            case 17:
                int i15 = this.b;
                mi6 mi6Var = ((hl9) this.c).e;
                try {
                    if (mi6Var.getLayout().getLineForOffset(i15) == 0) {
                        mi6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 18:
                xu9 xu9Var = (xu9) this.c;
                int i16 = this.b;
                av9 av9Var = xu9Var.f;
                if (xu9Var.c && av9Var.I != null && av9Var.a != null) {
                    xu9Var.d = true;
                    xu9Var.a.m(false);
                    try {
                        xu9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yu9 yu9Var = av9Var.I;
                    mm0 mm0Var = av9Var.a;
                    ky9 ky9Var = ((cy9) yu9Var).a;
                    ky9Var.r3(false);
                    ky9Var.t3.S(new hy9(ky9Var, mm0Var, i16), xu9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                p4a p4aVar = ((g4a) this.c).X;
                if (p4aVar != null && p4aVar.s != (i = ((i17 % 360) + 360) % 360)) {
                    p4aVar.s = i;
                    p4aVar.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        v18.e().k(298, 1, on6.M0(2131743355, null));
                    } else if (i18 == 2) {
                        v18.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.y0();
                csa csaVar = sessionsActivity.a;
                if (csaVar != null) {
                    csaVar.f();
                    return;
                }
                return;
            case 22:
                q2b q2bVar = (q2b) this.c;
                int i19 = this.b;
                s2b s2bVar = q2bVar.a;
                if (q2bVar.getUserConfig().o() && s2bVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = q2bVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (q2bVar.currentAccount == ztc.w0) {
                        a.ui_event = "main_shown";
                    }
                    if (!s2bVar.g && s2bVar.e()) {
                        s2bVar.c(a);
                        s2bVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                k6b k6bVar = (k6b) this.c;
                int i20 = this.b;
                za zaVar2 = k6bVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new rh(k6bVar, i20, (byte) 22));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((afb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                v18.f(this.b).k(219, Boolean.FALSE);
                ((dlb) this.c).i();
                return;
            case 26:
                vnb vnbVar = (vnb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = vnbVar.g;
                vnbVar.u(arrayList3);
                i11 i11Var = vnbVar.J;
                Collections.sort(arrayList3, i11Var);
                ArrayList arrayList4 = vnbVar.h;
                vnbVar.u(arrayList4);
                Collections.sort(arrayList4, i11Var);
                v18.f(i21).k(330, new Object[0]);
                return;
            case 27:
                qtb qtbVar = (qtb) this.c;
                int i22 = this.b;
                int i23 = qtbVar.c;
                qtbVar.k();
                qtbVar.b2 = false;
                aqb aqbVar = qtbVar.O1;
                File file = aqbVar.O0;
                if (file != null) {
                    file.delete();
                    aqbVar = qtbVar.O1;
                    aqbVar.O0 = null;
                }
                qtbVar.W(aqbVar, true);
                CharSequence[] charSequenceArr = {qtbVar.g1.getText()};
                if (ep7.s1(i23).m5()) {
                    arrayList = l47.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {qtbVar.O1.C0};
                if (ep7.s1(i23).m5()) {
                    arrayList2 = l47.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                aqb aqbVar2 = qtbVar.O1;
                if (TextUtils.equals(aqbVar2.C0, charSequenceArr[0]) && l47.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                aqbVar2.k = z;
                qtbVar.O1.C0 = new SpannableString(qtbVar.g1.getText());
                qtbVar.y();
                qtbVar.x();
                aqb aqbVar3 = qtbVar.O1;
                if (aqbVar3 != null && aqbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                qtbVar.S1 = i2;
                qtbVar.O1 = (aqb) qtbVar.L1.get(i22);
                qtbVar.N(0, 1);
                qtbVar.M(0, 1);
                qtbVar.h1.b.k3.O(false);
                qtbVar.g1.setText(qtbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                bnc bncVar = (bnc) this.c;
                int i24 = this.b;
                bncVar.U0();
                bncVar.a2 = i24;
                rmc.K0(bncVar.Z1);
                bncVar.V0();
                return;
        }
    }

    public do7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
