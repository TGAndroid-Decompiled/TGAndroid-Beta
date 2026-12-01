package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class ds8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ds8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xk0 xk0Var;
        tn9 tn9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                vh2 vh2Var = (vh2) view;
                int intValue = ((Integer) vh2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                vh2Var.c(z, true);
                return;
            case 1:
                os8 os8Var = (os8) obj;
                if (!os8Var.a) {
                    if (os8Var.y == 0 && os8Var.E) {
                        ((Activity) os8Var.getContext()).startActivityForResult(((MediaProjectionManager) os8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        os8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 2:
                jpc jpcVar = (jpc) obj;
                if (!jpcVar.a) {
                    if (jpcVar.x == 0) {
                        ((Activity) jpcVar.getContext()).startActivityForResult(((MediaProjectionManager) jpcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        jpcVar.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                ((h09) obj).dismiss();
                return;
            case 4:
                w19 w19Var = (w19) obj;
                ProxyListActivity proxyListActivity = w19Var.s;
                rja rjaVar = w19Var.d;
                ?? eVar = new e(null);
                eVar.e = new lha[3];
                eVar.f = new iqb[2];
                eVar.s = new v69[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new z19(eVar, (byte) 0);
                eVar.K = rjaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 5:
                ((n39) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 6:
                eg9 eg9Var = (eg9) obj;
                o51 o51Var = eg9Var.s;
                if (o51Var.e0 && !o51Var.R) {
                    o51Var.setLoading(true);
                    fg9 fg9Var = eg9Var.w;
                    CharSequence text = ((TextView) eg9Var.h.b).getText();
                    byte[] bArr = eg9Var.d.option;
                    String charSequence = eg9Var.n.getText().toString();
                    int i = fg9.r1;
                    fg9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 7:
                bg9 bg9Var = (bg9) ((uo0) obj).e;
                if (bg9Var != null) {
                    bg9Var.run();
                    return;
                }
                return;
            case 8:
                ((oh9) obj).performClick();
                return;
            case 9:
                hk9 hk9Var = (hk9) obj;
                nm9 nm9Var = hk9Var.h;
                if (nm9Var != null && (xk0Var = hk9Var.f) != null) {
                    en9 en9Var = nm9Var.a;
                    if (en9.z3(xk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
                        rl9 rl9Var = en9Var.R3;
                        if (rl9Var != null) {
                            rl9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        en9Var.g3.O(true);
                        rl9 rl9Var2 = en9Var.R3;
                        if (rl9Var2 != null) {
                            rl9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                vn9 vn9Var = (vn9) obj;
                xk0 xk0Var2 = vn9Var.a;
                if (xk0Var2 != null && (tn9Var = vn9Var.H) != null) {
                    ((an9) tn9Var).a.p3.l(xk0Var2);
                    return;
                }
                return;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    yx9 yx9Var = saveToGallerySettingsActivity.c;
                    l.put(yx9Var.d, yx9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 12:
                ((cz9) obj).onBackPressed();
                return;
            case 13:
                ((e24) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 14:
                ((wg5) obj).dismiss();
                return;
            case 15:
                r0a r0aVar = (r0a) ((zx0) obj).d;
                Activity activity = r0aVar.G;
                e eVar2 = r0aVar.H;
                int i2 = c71.i1;
                if (eVar2 != null && activity != null) {
                    final c71 c71Var = new c71((byte) 1, activity, false);
                    c71Var.u0 = false;
                    c71Var.t0 = false;
                    int i3 = zsb.d6;
                    c71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(zsb.f0(zsb.v0(zsb.i6, c71Var.H0), 1, -1));
                    xtb.s(imageView, zsb.Aj, c71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c71 c71Var2 = c71Var;
                            switch (b2) {
                                case 0:
                                    c71Var2.dismiss();
                                    return;
                                default:
                                    c71Var2.dismiss();
                                    sr3 q = sr3.q(c71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new or3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = gl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, rxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    x7b x7bVar = new x7b(activity, c71Var.a);
                    x7bVar.setStickerNum(9);
                    x7bVar.getImageReceiver().M(1);
                    linearLayout.addView(x7bVar, rxe.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = zsb.j5;
                    xtb.X(textView, i4, null);
                    et2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, rxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    xtb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ue6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, rxe.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(gl.o());
                    textView3.setText(ue6.M0(2131748443, null));
                    xtb.X(textView3, zsb.Ji, null);
                    int M2 = gl.M(8.0f);
                    int i5 = zsb.Fi;
                    int w0 = zsb.w0(null, i5, false);
                    int o = yn2.o(zsb.w0(null, i3, false), 120);
                    rf0 i0 = zsb.i0(M2, M2, M2, M2, w0, o, o);
                    ttb M3 = xtb.M(i5);
                    ttb g = xtb.g(i3, 120);
                    textView3.setBackground(i0);
                    xtb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, rxe.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(gl.o());
                    textView4.setText(ue6.M0(2131752050, null));
                    xtb.X(textView4, i5, null);
                    int M4 = gl.M(8.0f);
                    int o2 = yn2.o(zsb.w0(null, i5, false), 120);
                    rf0 i02 = zsb.i0(M4, M4, M4, M4, 0, o2, o2);
                    ttb g2 = xtb.g(i5, 120);
                    textView4.setBackground(i02);
                    xtb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, rxe.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    c71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new pf3(c71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c71 c71Var2 = c71Var;
                            switch (b2) {
                                case 0:
                                    c71Var2.dismiss();
                                    return;
                                default:
                                    c71Var2.dismiss();
                                    sr3 q = sr3.q(c71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new or3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    c71Var.show();
                    return;
                }
                return;
            case 16:
                jt0 jt0Var = ((t0a) obj).d;
                jt0Var.setText("");
                gl.F3(jt0Var);
                return;
            case 17:
                new kp8(((g1a) obj).b, 24, true).show();
                return;
            case 18:
                ((f2a) obj).R(false);
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                z77 z77Var = secretMediaViewer.g0;
                if (z77Var != null) {
                    TLRPC.Message message = z77Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        kj5 kj5Var = secretMediaViewer.r;
                        if (kj5Var.W) {
                            kj5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 20:
                t6a t6aVar = (t6a) obj;
                if (t6aVar.R1 instanceof TLRPC.User) {
                    o51 o51Var2 = t6aVar.Y1;
                    if (!o51Var2.R) {
                        o51Var2.setLoading(true);
                        t6aVar.T0((TLRPC.User) t6aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                Runnable runnable = ((o7a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                z8a z8aVar = (z8a) obj;
                oj ojVar = z8aVar.u1.a;
                oj ojVar2 = oj.b;
                if (ojVar == ojVar2) {
                    ojVar2 = oj.a;
                }
                z8aVar.z0(nj.j(0L, ojVar2), true, false, true);
                z8aVar.i1.setText("");
                return;
            case 23:
                SessionsActivity sessionsActivity = ((sfa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        za1.i0(sessionsActivity.getParentActivity(), 2, new qfa(sessionsActivity));
                        return;
                    }
                }
                return;
            case 24:
                nja njaVar = (nja) ((ix3) obj).w;
                ArrayList arrayList = njaVar.s;
                if (!arrayList.isEmpty()) {
                    njaVar.r = TextUtils.join(" ", arrayList).toString();
                    njaVar.n = false;
                    njaVar.d();
                    njaVar.x = null;
                    if (njaVar.b != 0) {
                        njaVar.b = (byte) 0;
                        mja mjaVar = njaVar.I;
                        if (mjaVar != null) {
                            ((di3) mjaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e eVar3 = ((nma) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 26:
                ((j0a) obj).run();
                return;
            case 27:
                goa goaVar = (goa) obj;
                if (goaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    eoa eoaVar = goaVar.d;
                    int i6 = goaVar.c[intValue2];
                    z77 z77Var2 = goaVar.b[intValue2];
                    zi4 zi4Var = ((xi4) ((eo3) eoaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
                    zi4Var.e(i6, goaVar, z77Var2, intValue2);
                    return;
                }
                return;
            case 28:
                kqa kqaVar = (kqa) obj;
                if (!kqaVar.y.f) {
                    if (kqaVar.x.f) {
                        hqa hqaVar = kqaVar.a;
                        byte b2 = kqaVar.b;
                        d6 d6Var = hqaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(b2);
                            return;
                        }
                        return;
                    } else if (kqaVar.c == jqa.b) {
                        gl.B3(4.0f, kqaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ((bwa) obj).dismiss();
                return;
        }
    }
}
