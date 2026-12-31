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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class uh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public uh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        gi8 gi8Var;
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
                ((tn1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                rq7 rq7Var = (rq7) ((to0) this.c).c;
                rq7Var.b[i4].A = true;
                rq7Var.y1(i4, true);
                if (i4 == 0) {
                    rq7Var.x1();
                    return;
                }
                return;
            case 3:
                ir7.a(this.b, (ayb) this.c);
                return;
            case 4:
                pr7 pr7Var = (pr7) this.c;
                pr7Var.K = this.b;
                za zaVar = pr7Var.a;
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
                ((ew7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((qz7) this.c).A0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zhf.h(i6).n);
                ((fo5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                int i8 = i7 + 1;
                if (i8 < 6 && (gi8Var = photoViewer.i0) != null) {
                    gi8Var.invalidate();
                    pm.i3(new uh7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                wi8 wi8Var = (wi8) this.c;
                int i9 = this.b;
                uh8 uh8Var = wi8Var.a;
                TextView textView = uh8Var.e;
                ti8 ti8Var = uh8Var.h;
                RadialProgressView radialProgressView = uh8Var.n;
                TextView textView2 = uh8Var.d;
                textView.setVisibility(8);
                uh8Var.f.setVisibility(8);
                LinearLayout linearLayout = uh8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new vi8(wi8Var, (byte) 0));
                }
                if (ti8Var.getAlpha() == 1.0f) {
                    ti8Var.animate().cancel();
                    ti8Var.animate().alpha(0.0f).setDuration(150L).setListener(new vi8(wi8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(rf6.M0(2131742140, null));
                                return;
                            }
                        }
                        textView2.setText(rf6.M0(2131742141, null));
                        textView.setText(rf6.M0(2131742139, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ln6(wi8Var, (byte) 24));
                        return;
                    }
                    textView2.setText(rf6.M0(2131742143, null));
                    return;
                }
                textView2.setText(rf6.M0(2131742142, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131746178, null);
                alertDialog$Builder.a.X = rf6.M0(2131746179, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new qi(profileActivity, i10, (byte) 20));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                vw8 vw8Var = (vw8) this.c;
                int i11 = this.b;
                vw8Var.h.e.getNotificationCenter().n(vw8Var.h.e, 110);
                ProfileActivity profileActivity2 = vw8Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    j4h.u(vw8Var.getContext(), (String) vw8Var.h.e.getMessagesController().r4.G2.g);
                } else {
                    gg7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.A4(0L, str);
                }
                vw8Var.h.e.getNotificationCenter().b(vw8Var.h.e, 110);
                vw8Var.h.e.w4(false, false);
                return;
            case 13:
                xz8 xz8Var = (xz8) this.c;
                int i12 = this.b;
                xz8Var.getClass();
                MediaController x = MediaController.x();
                z77 z77Var = x.y0;
                if (z77Var == null) {
                    z = -1;
                } else {
                    z = x.z(z77Var);
                }
                ReentrantLock reentrantLock = xz8Var.a;
                reentrantLock.lock();
                try {
                    if (xz8Var.h == i12 && z >= 0) {
                        xz8Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                n29 n29Var = (n29) this.c;
                int i13 = this.b;
                pm.x1(n29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = n29Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (l8d) this.c);
                return;
            case 16:
                z69 z69Var = (z69) this.c;
                int i14 = this.b;
                z69Var.X0 = false;
                if (z69Var.Y0) {
                    z69Var.y(true);
                    return;
                }
                z69Var.c1 = i14;
                z69Var.E();
                z69Var.t();
                return;
            case 17:
                int i15 = this.b;
                aa6 aa6Var = ((y99) this.c).e;
                try {
                    if (aa6Var.getLayout().getLineForOffset(i15) == 0) {
                        aa6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 18:
                kj9 kj9Var = (kj9) this.c;
                int i16 = this.b;
                nj9 nj9Var = kj9Var.f;
                if (kj9Var.c && nj9Var.I != null && nj9Var.a != null) {
                    kj9Var.d = true;
                    kj9Var.a.m(false);
                    try {
                        kj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    lj9 lj9Var = nj9Var.I;
                    hm0 hm0Var = nj9Var.a;
                    om9 om9Var = ((gm9) lj9Var).a;
                    om9Var.t3(false);
                    om9Var.s3.f0(new lm9(om9Var, hm0Var, i16), kj9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                is9 is9Var = ((zr9) this.c).X;
                if (is9Var != null && is9Var.v != (i = ((i17 % 360) + 360) % 360)) {
                    is9Var.v = i;
                    is9Var.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                l5 l5Var = (l5) this.c;
                try {
                    if (i18 == 1) {
                        ws7.e().k(302, 1, rf6.M0(2131743246, null));
                    } else if (i18 == 2) {
                        ws7.f(l5Var.a).k(321, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.y0();
                st stVar = sessionsActivity.a;
                if (stVar != null) {
                    stVar.f();
                    return;
                }
                return;
            case 22:
                hoa hoaVar = (hoa) this.c;
                int i19 = this.b;
                if (hoaVar.getUserConfig().o()) {
                    if (hoaVar.R.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        g6c j = hoaVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (hoaVar.currentAccount == zhf.w0 && !hoaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        hoaVar.R.a(j);
                    }
                    if (hoaVar.x && i19 >= 0) {
                        boolean r = hoaVar.r();
                        boolean z4 = hoaVar.a;
                        if (r) {
                            if (z4 || hoaVar.p()) {
                                z3 = true;
                            }
                            hoaVar.d("resume", z3);
                            return;
                        } else if (!z4 && !hoaVar.p()) {
                            hoaVar.y();
                            return;
                        } else {
                            hoaVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                asa asaVar = (asa) this.c;
                int i20 = this.b;
                za zaVar2 = asaVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qi(asaVar, i20, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((l0b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                ws7.f(this.b).k(222, Boolean.FALSE);
                ((e6b) this.c).i();
                return;
            case 26:
                t8b t8bVar = (t8b) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = t8bVar.g;
                t8bVar.u(arrayList3);
                q01 q01Var = t8bVar.J;
                Collections.sort(arrayList3, q01Var);
                ArrayList arrayList4 = t8bVar.h;
                t8bVar.u(arrayList4);
                Collections.sort(arrayList4, q01Var);
                ws7.f(i21).k(334, new Object[0]);
                return;
            case 27:
                neb nebVar = (neb) this.c;
                int i22 = this.b;
                int i23 = nebVar.c;
                nebVar.k();
                nebVar.b2 = false;
                bbb bbbVar = nebVar.O1;
                File file = bbbVar.O0;
                if (file != null) {
                    file.delete();
                    bbbVar = nebVar.O1;
                    bbbVar.O0 = null;
                }
                nebVar.W(bbbVar, true);
                CharSequence[] charSequenceArr = {nebVar.g1.getText()};
                if (gg7.w1(i23).q5()) {
                    arrayList = cw6.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {nebVar.O1.C0};
                if (gg7.w1(i23).q5()) {
                    arrayList2 = cw6.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                bbb bbbVar2 = nebVar.O1;
                if (TextUtils.equals(bbbVar2.C0, charSequenceArr[0]) && cw6.N(arrayList, arrayList2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                bbbVar2.k = z2;
                nebVar.O1.C0 = new SpannableString(nebVar.g1.getText());
                nebVar.y();
                nebVar.x();
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null && bbbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                nebVar.S1 = i2;
                nebVar.O1 = (bbb) nebVar.L1.get(i22);
                nebVar.N(0, 1);
                nebVar.M(0, 1);
                nebVar.h1.b.j3.O(false);
                nebVar.g1.setText(nebVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ute uteVar = (ute) this.c;
                int i24 = this.b;
                za zaVar3 = uteVar.a;
                if (zaVar3 != null) {
                    zaVar3.k1(new qi(uteVar, i24, (byte) 23));
                    return;
                }
                return;
        }
    }

    public uh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
