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
public final class mi7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public mi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        wl8 wl8Var;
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
                    SQLiteDatabase sQLiteDatabase = cm7.a0(i4).b;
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
                pt7 pt7Var = (pt7) ((ko0) this.c).c;
                pt7Var.b[i5].z = true;
                pt7Var.t1(i5, true);
                if (i5 == 0) {
                    pt7Var.s1();
                    return;
                }
                return;
            case 4:
                hu7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                ou7 ou7Var = (ou7) this.c;
                ou7Var.H = this.b;
                za zaVar = ou7Var.a;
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
                ((az7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((d28) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ilc.h(i7).n);
                ((ir5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (wl8Var = photoViewer.f0) != null) {
                    wl8Var.invalidate();
                    bm.g3(new mi7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                lm8 lm8Var = (lm8) this.c;
                int i10 = this.b;
                jl8 jl8Var = lm8Var.a;
                TextView textView = jl8Var.e;
                wb wbVar = jl8Var.h;
                RadialProgressView radialProgressView = jl8Var.n;
                TextView textView2 = jl8Var.d;
                textView.setVisibility(8);
                jl8Var.f.setVisibility(8);
                LinearLayout linearLayout = jl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new km8(lm8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new km8(lm8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ki6.M0(2131742288, null));
                                return;
                            }
                        }
                        textView2.setText(ki6.M0(2131742289, null));
                        textView.setText(ki6.M0(2131742287, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new gc7(lm8Var, (byte) 21));
                        return;
                    }
                    textView2.setText(ki6.M0(2131742291, null));
                    return;
                }
                textView2.setText(ki6.M0(2131742290, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131746289, null);
                alertDialog$Builder.a.U = ki6.M0(2131746290, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new qh(profileActivity, i11, (byte) 18));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                a19 a19Var = (a19) this.c;
                int i12 = this.b;
                a19Var.h.f.getNotificationCenter().n(a19Var.h.f, 110);
                ProfileActivity profileActivity2 = a19Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(a19Var.getContext(), a19Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    oj7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                a19Var.h.f.getNotificationCenter().b(a19Var.h.f, 110);
                a19Var.h.f.k4(false, false);
                return;
            case 14:
                w69 w69Var = (w69) this.c;
                int i13 = this.b;
                bm.w1(w69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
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
                fb9 fb9Var = (fb9) this.c;
                int i14 = this.b;
                fb9Var.W0 = false;
                if (fb9Var.X0) {
                    fb9Var.y(true);
                    return;
                }
                fb9Var.b1 = i14;
                fb9Var.E();
                fb9Var.t();
                return;
            case 17:
                int i15 = this.b;
                id6 id6Var = ((me9) this.c).e;
                try {
                    if (id6Var.getLayout().getLineForOffset(i15) == 0) {
                        id6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 18:
                ao9 ao9Var = (ao9) this.c;
                int i16 = this.b;
                do9 do9Var = ao9Var.f;
                if (ao9Var.c && do9Var.F != null && do9Var.a != null) {
                    ao9Var.d = true;
                    ao9Var.a.n(false);
                    try {
                        ao9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    bo9 bo9Var = do9Var.F;
                    wl0 wl0Var = do9Var.a;
                    mr9 mr9Var = ((er9) bo9Var).a;
                    mr9Var.r3(false);
                    mr9Var.q3.K(new jr9(mr9Var, wl0Var, i16), ao9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                ix9 ix9Var = ((yw9) this.c).N;
                if (ix9Var != null && ix9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    ix9Var.s = i;
                    ix9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        uv7.e().k(298, 1, ki6.M0(2131743391, null));
                    } else if (i18 == 2) {
                        uv7.f(k5Var.a).k(317, 6);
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
                gka gkaVar = sessionsActivity.a;
                if (gkaVar != null) {
                    gkaVar.f();
                    return;
                }
                return;
            case 22:
                vua vuaVar = (vua) this.c;
                int i19 = this.b;
                xua xuaVar = vuaVar.a;
                if (vuaVar.getUserConfig().o() && xuaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = vuaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (vuaVar.currentAccount == ilc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!xuaVar.g && xuaVar.e()) {
                        xuaVar.c(a);
                        xuaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                oya oyaVar = (oya) this.c;
                int i20 = this.b;
                za zaVar2 = oyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(oyaVar, i20, (byte) 19));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((g7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                uv7.f(this.b).k(219, Boolean.FALSE);
                ((ldb) this.c).i();
                return;
            case 26:
                egb egbVar = (egb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = egbVar.g;
                egbVar.u(arrayList3);
                s01 s01Var = egbVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = egbVar.h;
                egbVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                uv7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                zlb zlbVar = (zlb) this.c;
                int i22 = this.b;
                int i23 = zlbVar.c;
                zlbVar.k();
                zlbVar.Y1 = false;
                iib iibVar = zlbVar.L1;
                File file = iibVar.O0;
                if (file != null) {
                    file.delete();
                    iibVar = zlbVar.L1;
                    iibVar.O0 = null;
                }
                zlbVar.W(iibVar, true);
                CharSequence[] charSequenceArr = {zlbVar.d1.getText()};
                if (oj7.s1(i23).m5()) {
                    arrayList = sy6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {zlbVar.L1.C0};
                if (oj7.s1(i23).m5()) {
                    arrayList2 = sy6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                iib iibVar2 = zlbVar.L1;
                if (TextUtils.equals(iibVar2.C0, charSequenceArr[0]) && sy6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                iibVar2.k = z;
                zlbVar.L1.C0 = new SpannableString(zlbVar.d1.getText());
                zlbVar.y();
                zlbVar.x();
                iib iibVar3 = zlbVar.L1;
                if (iibVar3 != null && iibVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                zlbVar.P1 = i2;
                zlbVar.L1 = (iib) zlbVar.I1.get(i22);
                zlbVar.N(0, 1);
                zlbVar.M(0, 1);
                zlbVar.e1.b.h3.O(false);
                zlbVar.d1.setText(zlbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                lec lecVar = (lec) this.c;
                int i24 = this.b;
                lecVar.U0();
                lecVar.X1 = i24;
                bec.K0(lecVar.W1);
                lecVar.V0();
                return;
        }
    }

    public mi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
