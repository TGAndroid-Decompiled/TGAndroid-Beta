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
public final class ds7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public ds7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        yt8 yt8Var;
        String str;
        long z;
        int i;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z2;
        int i2;
        int i3 = 0;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((dq1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                c18 c18Var = (c18) ((aq0) this.c).c;
                c18Var.b[i4].A = true;
                c18Var.y1(i4, true);
                if (i4 == 0) {
                    c18Var.x1();
                    return;
                }
                return;
            case 3:
                u18.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                b28 b28Var = (b28) this.c;
                b28Var.K = this.b;
                za zaVar = b28Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i5);
                return;
            case 6:
                ((q68) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((ea8) this.c).B0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(i6).n);
                ((hx5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i8 = i7 + 1;
                if (i8 < 6 && (yt8Var = photoViewer.i0) != null) {
                    yt8Var.invalidate();
                    cn.h3(new ds7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                nu8 nu8Var = (nu8) this.c;
                int i9 = this.b;
                lt8 lt8Var = nu8Var.a;
                TextView textView = lt8Var.e;
                wb wbVar = lt8Var.h;
                RadialProgressView radialProgressView = lt8Var.n;
                TextView textView2 = lt8Var.d;
                textView.setVisibility(8);
                lt8Var.f.setVisibility(8);
                LinearLayout linearLayout = lt8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new mu8(nu8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new mu8(nu8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(xo6.M0(2131742174, null));
                                return;
                            }
                        }
                        textView2.setText(xo6.M0(2131742175, null));
                        textView.setText(xo6.M0(2131742173, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new jx6(nu8Var, (byte) 23));
                        return;
                    }
                    textView2.setText(xo6.M0(2131742177, null));
                    return;
                }
                textView2.setText(xo6.M0(2131742176, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131746208, null);
                alertDialog$Builder.a.X = xo6.M0(2131746209, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new ri(profileActivity, i10, (byte) 20));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                d99 d99Var = (d99) this.c;
                int i11 = this.b;
                d99Var.h.e.getNotificationCenter().n(d99Var.h.e, 110);
                ProfileActivity profileActivity2 = d99Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    m31.u(d99Var.getContext(), d99Var.h.e.getMessagesController().r4.D2.f);
                } else {
                    pq7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.A4(0L, str);
                }
                d99Var.h.e.getNotificationCenter().b(d99Var.h.e, 110);
                d99Var.h.e.w4(false, false);
                return;
            case 13:
                kc9 kc9Var = (kc9) this.c;
                int i12 = this.b;
                kc9Var.getClass();
                MediaController x = MediaController.x();
                fi7 fi7Var = x.y0;
                if (fi7Var == null) {
                    z = -1;
                } else {
                    z = x.z(fi7Var);
                }
                ReentrantLock reentrantLock = kc9Var.a;
                reentrantLock.lock();
                try {
                    if (kc9Var.h == i12 && z >= 0) {
                        kc9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                gf9 gf9Var = (gf9) this.c;
                int i13 = this.b;
                cn.x1(gf9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = gf9Var.a;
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
                uj9 uj9Var = (uj9) this.c;
                int i14 = this.b;
                uj9Var.X0 = false;
                if (uj9Var.Y0) {
                    uj9Var.y(true);
                    return;
                }
                uj9Var.c1 = i14;
                uj9Var.E();
                uj9Var.t();
                return;
            case 17:
                int i15 = this.b;
                vj6 vj6Var = ((bn9) this.c).e;
                try {
                    if (vj6Var.getLayout().getLineForOffset(i15) == 0) {
                        vj6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 18:
                pw9 pw9Var = (pw9) this.c;
                int i16 = this.b;
                sw9 sw9Var = pw9Var.f;
                if (pw9Var.c && sw9Var.I != null && sw9Var.a != null) {
                    pw9Var.d = true;
                    pw9Var.a.m(false);
                    try {
                        pw9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qw9 qw9Var = sw9Var.I;
                    nn0 nn0Var = sw9Var.a;
                    b0a b0aVar = ((tz9) qw9Var).a;
                    b0aVar.s3(false);
                    b0aVar.s3.Z(new yz9(b0aVar, nn0Var, i16), pw9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                e6a e6aVar = ((v5a) this.c).X;
                if (e6aVar != null && e6aVar.s != (i = ((i17 % 360) + 360) % 360)) {
                    e6aVar.s = i;
                    e6aVar.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        j38.e().k(302, 1, xo6.M0(2131743279, null));
                    } else if (i18 == 2) {
                        j38.f(k5Var.a).k(321, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                uta utaVar = sessionsActivity.a;
                if (utaVar != null) {
                    utaVar.f();
                    return;
                }
                return;
            case 22:
                k4b k4bVar = (k4b) this.c;
                int i19 = this.b;
                if (k4bVar.getUserConfig().o()) {
                    if (k4bVar.R.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        TL_account.inputSimBindDiagnosticEvent j = k4bVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (k4bVar.currentAccount == hwc.w0 && !k4bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        k4bVar.R.a(j);
                    }
                    if (k4bVar.x && i19 >= 0) {
                        boolean r = k4bVar.r();
                        boolean z4 = k4bVar.a;
                        if (r) {
                            if (z4 || k4bVar.p()) {
                                z3 = true;
                            }
                            k4bVar.d("resume", z3);
                            return;
                        } else if (!z4 && !k4bVar.p()) {
                            k4bVar.y();
                            return;
                        } else {
                            k4bVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                g8b g8bVar = (g8b) this.c;
                int i20 = this.b;
                za zaVar2 = g8bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new ri(g8bVar, i20, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((ygb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                j38.f(this.b).k(222, Boolean.FALSE);
                ((bnb) this.c).i();
                return;
            case 26:
                upb upbVar = (upb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = upbVar.g;
                upbVar.u(arrayList3);
                i21 i21Var = upbVar.J;
                Collections.sort(arrayList3, i21Var);
                ArrayList arrayList4 = upbVar.h;
                upbVar.u(arrayList4);
                Collections.sort(arrayList4, i21Var);
                j38.f(i21).k(334, new Object[0]);
                return;
            case 27:
                svb svbVar = (svb) this.c;
                int i22 = this.b;
                int i23 = svbVar.c;
                svbVar.k();
                svbVar.b2 = false;
                bsb bsbVar = svbVar.O1;
                File file = bsbVar.O0;
                if (file != null) {
                    file.delete();
                    bsbVar = svbVar.O1;
                    bsbVar.O0 = null;
                }
                svbVar.W(bsbVar, true);
                CharSequence[] charSequenceArr = {svbVar.g1.getText()};
                if (pq7.v1(i23).q5()) {
                    arrayList = x57.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {svbVar.O1.C0};
                if (pq7.v1(i23).q5()) {
                    arrayList2 = x57.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                bsb bsbVar2 = svbVar.O1;
                if (TextUtils.equals(bsbVar2.C0, charSequenceArr[0]) && x57.N(arrayList, arrayList2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                bsbVar2.k = z2;
                svbVar.O1.C0 = new SpannableString(svbVar.g1.getText());
                svbVar.y();
                svbVar.x();
                bsb bsbVar3 = svbVar.O1;
                if (bsbVar3 != null && bsbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                svbVar.S1 = i2;
                svbVar.O1 = (bsb) svbVar.L1.get(i22);
                svbVar.N(0, 1);
                svbVar.M(0, 1);
                svbVar.h1.b.j3.O(false);
                svbVar.g1.setText(svbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                gpc gpcVar = (gpc) this.c;
                int i24 = this.b;
                gpcVar.V0();
                gpcVar.a2 = i24;
                voc.L0(gpcVar.Z1);
                gpcVar.W0();
                return;
        }
    }

    public ds7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
