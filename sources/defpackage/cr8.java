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
public final class cr8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public cr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        mk0 mk0Var;
        tm9 tm9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ch2 ch2Var = (ch2) view;
                int intValue = ((Integer) ch2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                ch2Var.c(z, true);
                return;
            case 1:
                nr8 nr8Var = (nr8) obj;
                if (!nr8Var.a) {
                    if (nr8Var.y == 0 && nr8Var.E) {
                        ((Activity) nr8Var.getContext()).startActivityForResult(((MediaProjectionManager) nr8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        nr8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 2:
                hoc hocVar = (hoc) obj;
                if (!hocVar.a) {
                    if (hocVar.x == 0) {
                        ((Activity) hocVar.getContext()).startActivityForResult(((MediaProjectionManager) hocVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        hocVar.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                ((hz8) obj).dismiss();
                return;
            case 4:
                w09 w09Var = (w09) obj;
                ProxyListActivity proxyListActivity = w09Var.s;
                pia piaVar = w09Var.d;
                ?? eVar = new e(null);
                eVar.e = new kga[3];
                eVar.f = new fpb[2];
                eVar.s = new w59[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new z09(eVar, (byte) 0);
                eVar.K = piaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 5:
                ((n29) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 6:
                df9 df9Var = (df9) obj;
                d51 d51Var = df9Var.s;
                if (d51Var.e0 && !d51Var.R) {
                    d51Var.setLoading(true);
                    ef9 ef9Var = df9Var.w;
                    CharSequence text = ((TextView) df9Var.h.b).getText();
                    byte[] bArr = df9Var.d.option;
                    String charSequence = df9Var.n.getText().toString();
                    int i = ef9.v1;
                    ef9Var.L0(text, bArr, charSequence);
                    return;
                }
                return;
            case 7:
                bf9 bf9Var = (bf9) ((jo0) obj).e;
                if (bf9Var != null) {
                    bf9Var.run();
                    return;
                }
                return;
            case 8:
                ((ng9) obj).performClick();
                return;
            case 9:
                hj9 hj9Var = (hj9) obj;
                nl9 nl9Var = hj9Var.h;
                if (nl9Var != null && (mk0Var = hj9Var.f) != null) {
                    em9 em9Var = nl9Var.a;
                    if (em9.w3(mk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
                        rk9 rk9Var = em9Var.R3;
                        if (rk9Var != null) {
                            rk9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        em9Var.g3.O(true);
                        rk9 rk9Var2 = em9Var.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                vm9 vm9Var = (vm9) obj;
                mk0 mk0Var2 = vm9Var.a;
                if (mk0Var2 != null && (tm9Var = vm9Var.H) != null) {
                    ((am9) tm9Var).a.p3.B(mk0Var2);
                    return;
                }
                return;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    zw9 zw9Var = saveToGallerySettingsActivity.c;
                    l.put(zw9Var.d, zw9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 12:
                ((dy9) obj).onBackPressed();
                return;
            case 13:
                ((i14) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 14:
                ((zf5) obj).dismiss();
                return;
            case 15:
                rz9 rz9Var = (rz9) ((ox0) obj).d;
                Activity activity = rz9Var.G;
                e eVar2 = rz9Var.H;
                int i2 = r61.m1;
                if (eVar2 != null && activity != null) {
                    final r61 r61Var = new r61((byte) 1, activity, false);
                    r61Var.w0 = false;
                    r61Var.v0 = false;
                    int i3 = xrb.d6;
                    r61Var.L(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(xrb.f0(xrb.v0(xrb.i6, r61Var.J0), 1, -1));
                    vsb.s(imageView, xrb.Aj, r61Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            r61 r61Var2 = r61Var;
                            switch (b2) {
                                case 0:
                                    r61Var2.dismiss();
                                    return;
                                default:
                                    r61Var2.dismiss();
                                    yq3 q = yq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new uq3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = hl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, rwe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    v6b v6bVar = new v6b(activity, r61Var.a);
                    v6bVar.setStickerNum(9);
                    v6bVar.getImageReceiver().M(1);
                    linearLayout.addView(v6bVar, rwe.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = xrb.j5;
                    vsb.X(textView, i4, null);
                    ls2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, rwe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    vsb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(xd6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, rwe.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(hl.o());
                    textView3.setText(xd6.M0(2131748443, null));
                    vsb.X(textView3, xrb.Ji, null);
                    int M2 = hl.M(8.0f);
                    int i5 = xrb.Fi;
                    int w0 = xrb.w0(null, i5, false);
                    int o = fn2.o(xrb.w0(null, i3, false), 120);
                    hf0 i0 = xrb.i0(M2, M2, M2, M2, w0, o, o);
                    rsb M3 = vsb.M(i5);
                    rsb g = vsb.g(i3, 120);
                    textView3.setBackground(i0);
                    vsb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, rwe.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(hl.o());
                    textView4.setText(xd6.M0(2131752050, null));
                    vsb.X(textView4, i5, null);
                    int M4 = hl.M(8.0f);
                    int o2 = fn2.o(xrb.w0(null, i5, false), 120);
                    hf0 i02 = xrb.i0(M4, M4, M4, M4, 0, o2, o2);
                    rsb g2 = vsb.g(i5, 120);
                    textView4.setBackground(i02);
                    vsb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, rwe.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    r61Var.O = nestedScrollView;
                    textView3.setOnClickListener(new ve3(r61Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            r61 r61Var2 = r61Var;
                            switch (b2) {
                                case 0:
                                    r61Var2.dismiss();
                                    return;
                                default:
                                    r61Var2.dismiss();
                                    yq3 q = yq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new uq3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    r61Var.show();
                    return;
                }
                return;
            case 16:
                xs0 xs0Var = ((tz9) obj).d;
                xs0Var.setText("");
                hl.F3(xs0Var);
                return;
            case 17:
                new io8(((g0a) obj).b, 24, true).show();
                return;
            case 18:
                ((g1a) obj).S(false);
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                a77 a77Var = secretMediaViewer.g0;
                if (a77Var != null) {
                    TLRPC.Message message = a77Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ni5 ni5Var = secretMediaViewer.r;
                        if (ni5Var.W) {
                            ni5Var.f(true);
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
                u5a u5aVar = (u5a) obj;
                if (u5aVar.V1 instanceof TLRPC.User) {
                    d51 d51Var2 = u5aVar.c2;
                    if (!d51Var2.R) {
                        d51Var2.setLoading(true);
                        u5aVar.Z0((TLRPC.User) u5aVar.V1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                Runnable runnable = ((o6a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                z7a z7aVar = (z7a) obj;
                pj pjVar = z7aVar.y1.a;
                pj pjVar2 = pj.b;
                if (pjVar == pjVar2) {
                    pjVar2 = pj.a;
                }
                z7aVar.F0(oj.j(0L, pjVar2), true, false, true);
                z7aVar.m1.setText("");
                return;
            case 23:
                SessionsActivity sessionsActivity = ((rea) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        na1.i0(sessionsActivity.getParentActivity(), 2, new pea(sessionsActivity));
                        return;
                    }
                }
                return;
            case 24:
                lia liaVar = (lia) ((kw3) obj).w;
                ArrayList arrayList = liaVar.s;
                if (!arrayList.isEmpty()) {
                    liaVar.r = TextUtils.join(" ", arrayList).toString();
                    liaVar.n = false;
                    liaVar.d();
                    liaVar.x = null;
                    if (liaVar.b != 0) {
                        liaVar.b = (byte) 0;
                        kia kiaVar = liaVar.I;
                        if (kiaVar != null) {
                            ((jh3) kiaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e eVar3 = ((kla) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 26:
                ((q0a) obj).run();
                return;
            case 27:
                dna dnaVar = (dna) obj;
                if (dnaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    ana anaVar = dnaVar.d;
                    int i6 = dnaVar.c[intValue2];
                    a77 a77Var2 = dnaVar.b[intValue2];
                    ci4 ci4Var = ((ai4) ((zh4) anaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
                    ci4Var.e(i6, dnaVar, a77Var2, intValue2);
                    return;
                }
                return;
            case 28:
                fpa fpaVar = (fpa) obj;
                if (!fpaVar.y.f) {
                    if (fpaVar.x.f) {
                        cpa cpaVar = fpaVar.a;
                        boolean z2 = fpaVar.b;
                        d6 d6Var = cpaVar.f0;
                        if (d6Var != null) {
                            d6Var.b(z2 ? 1 : 0);
                            return;
                        }
                        return;
                    } else if (fpaVar.c == epa.b) {
                        hl.B3(4.0f, fpaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ((ava) obj).dismiss();
                return;
        }
    }
}
