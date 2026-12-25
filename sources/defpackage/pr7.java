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
public final class pr7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public pr7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ys8 ys8Var;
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
                ((bq1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                o08 o08Var = (o08) ((zp0) this.c).c;
                o08Var.b[i4].A = true;
                o08Var.y1(i4, true);
                if (i4 == 0) {
                    o08Var.x1();
                    return;
                }
                return;
            case 3:
                g18.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                n18 n18Var = (n18) this.c;
                n18Var.K = this.b;
                za zaVar = n18Var.a;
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
                ((c68) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((g98) this.c).B0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yuc.h(i6).n);
                ((dx5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i8 = i7 + 1;
                if (i8 < 6 && (ys8Var = photoViewer.i0) != null) {
                    ys8Var.invalidate();
                    cn.h3(new pr7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                nt8 nt8Var = (nt8) this.c;
                int i9 = this.b;
                ls8 ls8Var = nt8Var.a;
                TextView textView = ls8Var.e;
                wb wbVar = ls8Var.h;
                RadialProgressView radialProgressView = ls8Var.n;
                TextView textView2 = ls8Var.d;
                textView.setVisibility(8);
                ls8Var.f.setVisibility(8);
                LinearLayout linearLayout = ls8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new mt8(nt8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new mt8(nt8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(uo6.M0(2131742177, null));
                                return;
                            }
                        }
                        textView2.setText(uo6.M0(2131742178, null));
                        textView.setText(uo6.M0(2131742176, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new tw6(nt8Var, (byte) 24));
                        return;
                    }
                    textView2.setText(uo6.M0(2131742180, null));
                    return;
                }
                textView2.setText(uo6.M0(2131742179, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131746211, null);
                alertDialog$Builder.a.X = uo6.M0(2131746212, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new ri(profileActivity, i10, (byte) 20));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                g89 g89Var = (g89) this.c;
                int i11 = this.b;
                g89Var.h.e.getNotificationCenter().n(g89Var.h.e, 110);
                ProfileActivity profileActivity2 = g89Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().B4(0L, "PREMIUM_GRACE");
                    k31.u(g89Var.getContext(), g89Var.h.e.getMessagesController().r4.D2.f);
                } else {
                    cq7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.B4(0L, str);
                }
                g89Var.h.e.getNotificationCenter().b(g89Var.h.e, 110);
                g89Var.h.e.w4(false, false);
                return;
            case 13:
                lb9 lb9Var = (lb9) this.c;
                int i12 = this.b;
                lb9Var.getClass();
                MediaController x = MediaController.x();
                qh7 qh7Var = x.y0;
                if (qh7Var == null) {
                    z = -1;
                } else {
                    z = x.z(qh7Var);
                }
                ReentrantLock reentrantLock = lb9Var.a;
                reentrantLock.lock();
                try {
                    if (lb9Var.h == i12 && z >= 0) {
                        lb9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                he9 he9Var = (he9) this.c;
                int i13 = this.b;
                cn.x1(he9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = he9Var.a;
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
                ui9 ui9Var = (ui9) this.c;
                int i14 = this.b;
                ui9Var.X0 = false;
                if (ui9Var.Y0) {
                    ui9Var.y(true);
                    return;
                }
                ui9Var.c1 = i14;
                ui9Var.E();
                ui9Var.t();
                return;
            case 17:
                int i15 = this.b;
                tj6 tj6Var = ((bm9) this.c).e;
                try {
                    if (tj6Var.getLayout().getLineForOffset(i15) == 0) {
                        tj6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 18:
                pv9 pv9Var = (pv9) this.c;
                int i16 = this.b;
                sv9 sv9Var = pv9Var.f;
                if (pv9Var.c && sv9Var.I != null && sv9Var.a != null) {
                    pv9Var.d = true;
                    pv9Var.a.m(false);
                    try {
                        pv9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qv9 qv9Var = sv9Var.I;
                    mn0 mn0Var = sv9Var.a;
                    az9 az9Var = ((sy9) qv9Var).a;
                    az9Var.t3(false);
                    az9Var.s3.a0(new xy9(az9Var, mn0Var, i16), pv9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                d5a d5aVar = ((u4a) this.c).X;
                if (d5aVar != null && d5aVar.v != (i = ((i17 % 360) + 360) % 360)) {
                    d5aVar.v = i;
                    d5aVar.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        v28.e().k(302, 1, uo6.M0(2131743282, null));
                    } else if (i18 == 2) {
                        v28.f(k5Var.a).k(321, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                tsa tsaVar = sessionsActivity.a;
                if (tsaVar != null) {
                    tsaVar.f();
                    return;
                }
                return;
            case 22:
                k3b k3bVar = (k3b) this.c;
                int i19 = this.b;
                if (k3bVar.getUserConfig().o()) {
                    if (k3bVar.R.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        TL_account.inputSimBindDiagnosticEvent j = k3bVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (k3bVar.currentAccount == yuc.w0 && !k3bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        k3bVar.R.a(j);
                    }
                    if (k3bVar.x && i19 >= 0) {
                        boolean r = k3bVar.r();
                        boolean z4 = k3bVar.a;
                        if (r) {
                            if (z4 || k3bVar.p()) {
                                z3 = true;
                            }
                            k3bVar.d("resume", z3);
                            return;
                        } else if (!z4 && !k3bVar.p()) {
                            k3bVar.y();
                            return;
                        } else {
                            k3bVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                h7b h7bVar = (h7b) this.c;
                int i20 = this.b;
                za zaVar2 = h7bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new ri(h7bVar, i20, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((zfb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                v28.f(this.b).k(222, Boolean.FALSE);
                ((cmb) this.c).i();
                return;
            case 26:
                uob uobVar = (uob) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = uobVar.g;
                uobVar.u(arrayList3);
                g21 g21Var = uobVar.J;
                Collections.sort(arrayList3, g21Var);
                ArrayList arrayList4 = uobVar.h;
                uobVar.u(arrayList4);
                Collections.sort(arrayList4, g21Var);
                v28.f(i21).k(334, new Object[0]);
                return;
            case 27:
                uub uubVar = (uub) this.c;
                int i22 = this.b;
                int i23 = uubVar.c;
                uubVar.k();
                uubVar.b2 = false;
                crb crbVar = uubVar.O1;
                File file = crbVar.O0;
                if (file != null) {
                    file.delete();
                    crbVar = uubVar.O1;
                    crbVar.O0 = null;
                }
                uubVar.W(crbVar, true);
                CharSequence[] charSequenceArr = {uubVar.g1.getText()};
                if (cq7.w1(i23).r5()) {
                    arrayList = i57.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {uubVar.O1.C0};
                if (cq7.w1(i23).r5()) {
                    arrayList2 = i57.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                crb crbVar2 = uubVar.O1;
                if (TextUtils.equals(crbVar2.C0, charSequenceArr[0]) && i57.N(arrayList, arrayList2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                crbVar2.k = z2;
                uubVar.O1.C0 = new SpannableString(uubVar.g1.getText());
                uubVar.y();
                uubVar.x();
                crb crbVar3 = uubVar.O1;
                if (crbVar3 != null && crbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                uubVar.S1 = i2;
                uubVar.O1 = (crb) uubVar.L1.get(i22);
                uubVar.N(0, 1);
                uubVar.M(0, 1);
                uubVar.h1.b.j3.O(false);
                uubVar.g1.setText(uubVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ync yncVar = (ync) this.c;
                int i24 = this.b;
                yncVar.V0();
                yncVar.a2 = i24;
                onc.L0(yncVar.Z1);
                yncVar.W0();
                return;
        }
    }

    public pr7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
