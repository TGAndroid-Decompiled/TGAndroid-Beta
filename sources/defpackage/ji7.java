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
public final class ji7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public ji7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        tl8 tl8Var;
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
                    SQLiteDatabase sQLiteDatabase = zl7.a0(i4).b;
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
                    bg4.g(e, true);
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
                mt7 mt7Var = (mt7) ((ko0) this.c).c;
                mt7Var.b[i5].z = true;
                mt7Var.t1(i5, true);
                if (i5 == 0) {
                    mt7Var.s1();
                    return;
                }
                return;
            case 4:
                eu7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                lu7 lu7Var = (lu7) this.c;
                lu7Var.H = this.b;
                za zaVar = lu7Var.a;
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
                ((xy7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((a28) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dlc.h(i7).n);
                ((fr5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (tl8Var = photoViewer.f0) != null) {
                    tl8Var.invalidate();
                    bm.g3(new ji7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                im8 im8Var = (im8) this.c;
                int i10 = this.b;
                fl8 fl8Var = im8Var.a;
                TextView textView = fl8Var.e;
                wb wbVar = fl8Var.h;
                RadialProgressView radialProgressView = fl8Var.n;
                TextView textView2 = fl8Var.d;
                textView.setVisibility(8);
                fl8Var.f.setVisibility(8);
                LinearLayout linearLayout = fl8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new hm8(im8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new hm8(im8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(hi6.M0(2131742288, null));
                                return;
                            }
                        }
                        textView2.setText(hi6.M0(2131742289, null));
                        textView.setText(hi6.M0(2131742287, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new dc7(im8Var, (byte) 21));
                        return;
                    }
                    textView2.setText(hi6.M0(2131742291, null));
                    return;
                }
                textView2.setText(hi6.M0(2131742290, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131746289, null);
                alertDialog$Builder.a.U = hi6.M0(2131746290, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new qh(profileActivity, i11, (byte) 18));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                x09 x09Var = (x09) this.c;
                int i12 = this.b;
                x09Var.h.f.getNotificationCenter().n(x09Var.h.f, 110);
                ProfileActivity profileActivity2 = x09Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(x09Var.getContext(), x09Var.h.f.getMessagesController().n4.x2.f);
                } else {
                    lj7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                x09Var.h.f.getNotificationCenter().b(x09Var.h.f, 110);
                x09Var.h.f.k4(false, false);
                return;
            case 14:
                t69 t69Var = (t69) this.c;
                int i13 = this.b;
                bm.w1(t69Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = t69Var.a;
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
                cb9 cb9Var = (cb9) this.c;
                int i14 = this.b;
                cb9Var.W0 = false;
                if (cb9Var.X0) {
                    cb9Var.y(true);
                    return;
                }
                cb9Var.b1 = i14;
                cb9Var.E();
                cb9Var.t();
                return;
            case 17:
                int i15 = this.b;
                fd6 fd6Var = ((je9) this.c).e;
                try {
                    if (fd6Var.getLayout().getLineForOffset(i15) == 0) {
                        fd6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 18:
                xn9 xn9Var = (xn9) this.c;
                int i16 = this.b;
                ao9 ao9Var = xn9Var.f;
                if (xn9Var.c && ao9Var.F != null && ao9Var.a != null) {
                    xn9Var.d = true;
                    xn9Var.a.n(false);
                    try {
                        xn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yn9 yn9Var = ao9Var.F;
                    wl0 wl0Var = ao9Var.a;
                    jr9 jr9Var = ((br9) yn9Var).a;
                    jr9Var.r3(false);
                    jr9Var.q3.K(new gr9(jr9Var, wl0Var, i16), xn9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                fx9 fx9Var = ((vw9) this.c).N;
                if (fx9Var != null && fx9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    fx9Var.s = i;
                    fx9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        rv7.e().k(298, 1, hi6.M0(2131743391, null));
                    } else if (i18 == 2) {
                        rv7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.s0();
                dka dkaVar = sessionsActivity.a;
                if (dkaVar != null) {
                    dkaVar.f();
                    return;
                }
                return;
            case 22:
                sua suaVar = (sua) this.c;
                int i19 = this.b;
                uua uuaVar = suaVar.a;
                if (suaVar.getUserConfig().o() && uuaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = suaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (suaVar.currentAccount == dlc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!uuaVar.g && uuaVar.e()) {
                        uuaVar.c(a);
                        uuaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                lya lyaVar = (lya) this.c;
                int i20 = this.b;
                za zaVar2 = lyaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(lyaVar, i20, (byte) 19));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((d7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                rv7.f(this.b).k(219, Boolean.FALSE);
                ((idb) this.c).i();
                return;
            case 26:
                bgb bgbVar = (bgb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = bgbVar.g;
                bgbVar.u(arrayList3);
                s01 s01Var = bgbVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = bgbVar.h;
                bgbVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                rv7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                ulb ulbVar = (ulb) this.c;
                int i22 = this.b;
                int i23 = ulbVar.c;
                ulbVar.k();
                ulbVar.Y1 = false;
                dib dibVar = ulbVar.L1;
                File file = dibVar.O0;
                if (file != null) {
                    file.delete();
                    dibVar = ulbVar.L1;
                    dibVar.O0 = null;
                }
                ulbVar.W(dibVar, true);
                CharSequence[] charSequenceArr = {ulbVar.d1.getText()};
                if (lj7.s1(i23).m5()) {
                    arrayList = py6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {ulbVar.L1.C0};
                if (lj7.s1(i23).m5()) {
                    arrayList2 = py6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                dib dibVar2 = ulbVar.L1;
                if (TextUtils.equals(dibVar2.C0, charSequenceArr[0]) && py6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                dibVar2.k = z;
                ulbVar.L1.C0 = new SpannableString(ulbVar.d1.getText());
                ulbVar.y();
                ulbVar.x();
                dib dibVar3 = ulbVar.L1;
                if (dibVar3 != null && dibVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ulbVar.P1 = i2;
                ulbVar.L1 = (dib) ulbVar.I1.get(i22);
                ulbVar.N(0, 1);
                ulbVar.M(0, 1);
                ulbVar.e1.b.h3.O(false);
                ulbVar.d1.setText(ulbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                hec hecVar = (hec) this.c;
                int i24 = this.b;
                hecVar.U0();
                hecVar.X1 = i24;
                xdc.K0(hecVar.W1);
                hecVar.V0();
                return;
        }
    }

    public ji7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
