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
public final class is8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public is8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xk0 xk0Var;
        xn9 xn9Var;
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
                ss8 ss8Var = (ss8) obj;
                if (!ss8Var.a) {
                    if (ss8Var.y == 0 && ss8Var.E) {
                        ((Activity) ss8Var.getContext()).startActivityForResult(((MediaProjectionManager) ss8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        ss8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 2:
                ppc ppcVar = (ppc) obj;
                if (!ppcVar.a) {
                    if (ppcVar.x == 0) {
                        ((Activity) ppcVar.getContext()).startActivityForResult(((MediaProjectionManager) ppcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        ppcVar.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                ((l09) obj).dismiss();
                return;
            case 4:
                a29 a29Var = (a29) obj;
                ProxyListActivity proxyListActivity = a29Var.s;
                vja vjaVar = a29Var.d;
                ?? eVar = new e(null);
                eVar.e = new pha[3];
                eVar.f = new nqb[2];
                eVar.s = new a79[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new d29(eVar, (byte) 0);
                eVar.K = vjaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 5:
                ((r39) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 6:
                hg9 hg9Var = (hg9) obj;
                o51 o51Var = hg9Var.s;
                if (o51Var.e0 && !o51Var.R) {
                    o51Var.setLoading(true);
                    ig9 ig9Var = hg9Var.w;
                    CharSequence text = ((TextView) hg9Var.h.b).getText();
                    byte[] bArr = hg9Var.d.option;
                    String charSequence = hg9Var.n.getText().toString();
                    int i = ig9.r1;
                    ig9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 7:
                fg9 fg9Var = (fg9) ((uo0) obj).e;
                if (fg9Var != null) {
                    fg9Var.run();
                    return;
                }
                return;
            case 8:
                ((rh9) obj).performClick();
                return;
            case 9:
                lk9 lk9Var = (lk9) obj;
                rm9 rm9Var = lk9Var.h;
                if (rm9Var != null && (xk0Var = lk9Var.f) != null) {
                    in9 in9Var = rm9Var.a;
                    if (in9.z3(xk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
                        vl9 vl9Var = in9Var.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        in9Var.g3.O(true);
                        vl9 vl9Var2 = in9Var.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                zn9 zn9Var = (zn9) obj;
                xk0 xk0Var2 = zn9Var.a;
                if (xk0Var2 != null && (xn9Var = zn9Var.H) != null) {
                    ((en9) xn9Var).a.p3.l(xk0Var2);
                    return;
                }
                return;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    cy9 cy9Var = saveToGallerySettingsActivity.c;
                    l.put(cy9Var.d, cy9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 12:
                ((gz9) obj).onBackPressed();
                return;
            case 13:
                ((e24) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 14:
                ((wg5) obj).dismiss();
                return;
            case 15:
                v0a v0aVar = (v0a) ((zx0) obj).d;
                Activity activity = v0aVar.G;
                e eVar2 = v0aVar.H;
                int i2 = c71.i1;
                if (eVar2 != null && activity != null) {
                    final c71 c71Var = new c71((byte) 1, activity, false);
                    c71Var.u0 = false;
                    c71Var.t0 = false;
                    int i3 = etb.d6;
                    c71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(etb.f0(etb.v0(etb.i6, c71Var.H0), 1, -1));
                    cub.s(imageView, etb.Aj, c71Var.H0, PorterDuff.Mode.SRC_ATOP);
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
                    frameLayout.addView(imageView, vxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    b8b b8bVar = new b8b(activity, c71Var.a);
                    b8bVar.setStickerNum(9);
                    b8bVar.getImageReceiver().M(1);
                    linearLayout.addView(b8bVar, vxe.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = etb.j5;
                    cub.X(textView, i4, null);
                    et2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, vxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    cub.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ue6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, vxe.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(gl.o());
                    textView3.setText(ue6.M0(2131748443, null));
                    cub.X(textView3, etb.Ji, null);
                    int M2 = gl.M(8.0f);
                    int i5 = etb.Fi;
                    int w0 = etb.w0(null, i5, false);
                    int o = yn2.o(etb.w0(null, i3, false), 120);
                    rf0 i0 = etb.i0(M2, M2, M2, M2, w0, o, o);
                    ytb M3 = cub.M(i5);
                    ytb g = cub.g(i3, 120);
                    textView3.setBackground(i0);
                    cub.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, vxe.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(gl.o());
                    textView4.setText(ue6.M0(2131752050, null));
                    cub.X(textView4, i5, null);
                    int M4 = gl.M(8.0f);
                    int o2 = yn2.o(etb.w0(null, i5, false), 120);
                    rf0 i02 = etb.i0(M4, M4, M4, M4, 0, o2, o2);
                    ytb g2 = cub.g(i5, 120);
                    textView4.setBackground(i02);
                    cub.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, vxe.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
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
                jt0 jt0Var = ((x0a) obj).d;
                jt0Var.setText("");
                gl.F3(jt0Var);
                return;
            case 17:
                new op8(((k1a) obj).b, 24, true).show();
                return;
            case 18:
                ((j2a) obj).R(false);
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
                x6a x6aVar = (x6a) obj;
                if (x6aVar.R1 instanceof TLRPC.User) {
                    o51 o51Var2 = x6aVar.Y1;
                    if (!o51Var2.R) {
                        o51Var2.setLoading(true);
                        x6aVar.T0((TLRPC.User) x6aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                Runnable runnable = ((s7a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                d9a d9aVar = (d9a) obj;
                oj ojVar = d9aVar.u1.a;
                oj ojVar2 = oj.b;
                if (ojVar == ojVar2) {
                    ojVar2 = oj.a;
                }
                d9aVar.z0(nj.j(0L, ojVar2), true, false, true);
                d9aVar.i1.setText("");
                return;
            case 23:
                SessionsActivity sessionsActivity = ((wfa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        za1.j0(sessionsActivity.getParentActivity(), 2, new ufa(sessionsActivity));
                        return;
                    }
                }
                return;
            case 24:
                rja rjaVar = (rja) ((ix3) obj).w;
                ArrayList arrayList = rjaVar.s;
                if (!arrayList.isEmpty()) {
                    rjaVar.r = TextUtils.join(" ", arrayList).toString();
                    rjaVar.n = false;
                    rjaVar.d();
                    rjaVar.x = null;
                    if (rjaVar.b != 0) {
                        rjaVar.b = (byte) 0;
                        qja qjaVar = rjaVar.I;
                        if (qjaVar != null) {
                            ((di3) qjaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e eVar3 = ((qma) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 26:
                ((n0a) obj).run();
                return;
            case 27:
                koa koaVar = (koa) obj;
                if (koaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    hoa hoaVar = koaVar.d;
                    int i6 = koaVar.c[intValue2];
                    z77 z77Var2 = koaVar.b[intValue2];
                    zi4 zi4Var = ((xi4) ((eo3) hoaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
                    zi4Var.e(i6, koaVar, z77Var2, intValue2);
                    return;
                }
                return;
            case 28:
                oqa oqaVar = (oqa) obj;
                if (!oqaVar.y.f) {
                    if (oqaVar.x.f) {
                        lqa lqaVar = oqaVar.a;
                        byte b2 = oqaVar.b;
                        d6 d6Var = lqaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(b2);
                            return;
                        }
                        return;
                    } else if (oqaVar.c == nqa.b) {
                        gl.B3(4.0f, oqaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ((fwa) obj).dismiss();
                return;
        }
    }
}
