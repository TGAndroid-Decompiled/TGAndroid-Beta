package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
public final class bo8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public bo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        rpc rpcVar;
        yjf yjfVar;
        hm0 hm0Var;
        dn9 dn9Var;
        byte b = this.a;
        ctg ctgVar = null;
        ctgVar = null;
        ctgVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                yn8 yn8Var = (yn8) obj;
                do8 do8Var = yn8Var.e.s;
                co8 co8Var = (co8) yn8Var.getTag(2131296587);
                if (co8Var.b.size() > 15) {
                    boolean z = co8Var.e;
                    co8Var.e = !z;
                    if (!z) {
                        co8Var.f = 10;
                    }
                    do8Var.y0(yn8Var);
                    do8Var.l1.X(true);
                    return;
                }
                return;
            case 1:
                PremiumPreviewFragment.B0();
                PremiumPreviewFragment.v0(((sq8) obj).n2, null, "profile", null);
                return;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                br8 br8Var = (br8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                br8 br8Var2 = premiumPreviewFragment.f;
                if (br8Var2 != null && (rpcVar = br8Var2.a) != null && rpcVar.transaction != null) {
                    String str = wj0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        ctgVar = obj2;
                    } else {
                        qf6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.v0(premiumPreviewFragment, br8Var, "settings", ctgVar);
                return;
            case 3:
                final er8 er8Var = (er8) obj;
                p8 p8Var = er8Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = er8Var.L2;
                    yjf yjfVar2 = new yjf() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            er8 er8Var2 = er8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    er8Var2.K2.b(false);
                                    er8Var2.dismiss();
                                    pm.i3(new cr8(er8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    er8Var2.K2.b(false);
                                    x3h.c((jxb) obj3, (FrameLayout) er8Var2.b, er8Var2.K0, new cr8(er8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    yjf yjfVar3 = new yjf() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            er8 er8Var2 = er8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    er8Var2.K2.b(false);
                                    er8Var2.dismiss();
                                    pm.i3(new cr8(er8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    er8Var2.K2.b(false);
                                    x3h.c((jxb) obj3, (FrameLayout) er8Var2.b, er8Var2.K0, new cr8(er8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = str2;
                    connectionsManager.sendRequest(tLMethod, new xo0(yjfVar3, yjfVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 4:
                ((gr8) obj).dismiss();
                return;
            case 5:
                qr8 qr8Var = ((pr8) obj).y;
                if (qr8Var.r && (yjfVar = qr8Var.f) != null) {
                    yjfVar.a(5);
                    return;
                }
                return;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                privacyControlActivity.showDialog(new gq8((e) privacyControlActivity, 27, false));
                return;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                bh2 bh2Var = (bh2) view;
                int intValue = ((Integer) bh2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                bh2Var.c(z2, true);
                return;
            case 8:
                ct8 ct8Var = (ct8) obj;
                if (!ct8Var.a) {
                    if (ct8Var.y == 0 && ct8Var.H) {
                        ((Activity) ct8Var.getContext()).startActivityForResult(((MediaProjectionManager) ct8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        ct8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 9:
                itf itfVar = (itf) obj;
                if (!itfVar.a) {
                    if (itfVar.x == 0) {
                        ((Activity) itfVar.getContext()).startActivityForResult(((MediaProjectionManager) itfVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        itfVar.a(false, true);
                        return;
                    }
                }
                return;
            case 10:
                ((u09) obj).dismiss();
                return;
            case 11:
                g29 g29Var = (g29) obj;
                ProxyListActivity proxyListActivity = g29Var.s;
                nia niaVar = g29Var.d;
                ?? eVar = new e(null);
                eVar.e = new iga[3];
                eVar.f = new hse[2];
                eVar.s = new h79[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new j29(eVar, (byte) 0);
                eVar.N = niaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 12:
                ((z39) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 13:
                ag9 ag9Var = (ag9) obj;
                k61 k61Var = ag9Var.s;
                if (k61Var.h0 && !k61Var.U) {
                    k61Var.setLoading(true);
                    bg9 bg9Var = ag9Var.w;
                    CharSequence text = ((TextView) ag9Var.h.b).getText();
                    byte[] bArr = ag9Var.d.option;
                    String charSequence = ag9Var.n.getText().toString();
                    int i = bg9.u1;
                    bg9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 14:
                zf9 zf9Var = (zf9) ((xp0) obj).e;
                if (zf9Var != null) {
                    zf9Var.run();
                    return;
                }
                return;
            case 15:
                vj9 vj9Var = (vj9) obj;
                xl9 xl9Var = vj9Var.h;
                if (xl9Var != null && (hm0Var = vj9Var.f) != null) {
                    om9 om9Var = xl9Var.a;
                    if (om9.C3(hm0Var)) {
                        mkc mkcVar = (mkc) hm0Var.b;
                        dl9 dl9Var = om9Var.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        mkcVar.open = !mkcVar.open;
                        om9Var.j3.O(true);
                        dl9 dl9Var2 = om9Var.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                fn9 fn9Var = (fn9) obj;
                hm0 hm0Var2 = fn9Var.a;
                if (hm0Var2 != null && (dn9Var = fn9Var.K) != null) {
                    ((km9) dn9Var).a.s3.N(hm0Var2);
                    return;
                }
                return;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    hx9 hx9Var = saveToGallerySettingsActivity.c;
                    l.put(hx9Var.d, hx9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 18:
                ((ny9) obj).onBackPressed();
                return;
            case 19:
                ((j24) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 20:
                ((lh5) obj).dismiss();
                return;
            case 21:
                b0a b0aVar = (b0a) ((xc) obj).d;
                Activity activity = b0aVar.J;
                e eVar2 = b0aVar.K;
                int i2 = x71.l1;
                if (eVar2 != null && activity != null) {
                    final x71 x71Var = new x71((byte) 1, activity, false);
                    x71Var.x0 = false;
                    x71Var.w0 = false;
                    int i3 = ave.X5;
                    x71Var.F(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(ave.d0(ave.u0(ave.c6, x71Var.K0), 1, -1));
                    bwe.s(imageView, ave.sj, x71Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231318);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            x71 x71Var2 = x71Var;
                            switch (b2) {
                                case 0:
                                    x71Var2.dismiss();
                                    return;
                                default:
                                    x71Var2.dismiss();
                                    ls3 q = ls3.q(x71Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new hs3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = pm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, g2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    s5b s5bVar = new s5b(activity, x71Var.a);
                    s5bVar.setStickerNum(9);
                    s5bVar.getImageReceiver().L(1);
                    linearLayout.addView(s5bVar, g2i.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = ave.d5;
                    bwe.X(textView, i4, null);
                    os2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, g2i.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    bwe.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(rf6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, g2i.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(pm.o());
                    textView3.setText(rf6.M0(2131748303, null));
                    bwe.X(textView3, ave.Bi, null);
                    int M2 = pm.M(8.0f);
                    int i5 = ave.xi;
                    int v0 = ave.v0(null, i5, false);
                    int p = en2.p(ave.v0(null, i3, false), 120);
                    rq9 h0 = ave.h0(M2, M2, M2, M2, v0, p, p);
                    xve M3 = bwe.M(i5);
                    xve g = bwe.g(i3, 120);
                    textView3.setBackground(h0);
                    bwe.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, g2i.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(pm.o());
                    textView4.setText(rf6.M0(2131752016, null));
                    bwe.X(textView4, i5, null);
                    int M4 = pm.M(8.0f);
                    int p2 = en2.p(ave.v0(null, i5, false), 120);
                    rq9 h02 = ave.h0(M4, M4, M4, M4, 0, p2, p2);
                    xve g2 = bwe.g(i5, 120);
                    textView4.setBackground(h02);
                    bwe.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, g2i.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    x71Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new ug3(x71Var, eVar2, (byte) 7));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            x71 x71Var2 = x71Var;
                            switch (b2) {
                                case 0:
                                    x71Var2.dismiss();
                                    return;
                                default:
                                    x71Var2.dismiss();
                                    ls3 q = ls3.q(x71Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new hs3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    x71Var.show();
                    return;
                }
                return;
            case 22:
                yc ycVar = ((d0a) obj).d;
                ycVar.setText("");
                pm.J3(ycVar);
                return;
            case 23:
                new gq8(((n0a) obj).b, 24, true).show();
                return;
            case 24:
                ((l1a) obj).Q(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                z77 z77Var = secretMediaViewer.j0;
                if (z77Var != null) {
                    fac facVar = z77Var.k;
                    if (facVar.destroyTime != 0 || facVar.ttl == Integer.MAX_VALUE) {
                        wj5 wj5Var = secretMediaViewer.r;
                        if (wj5Var.c0) {
                            wj5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((wv0) obj).finishFragment();
                return;
            case 27:
                y5a y5aVar = (y5a) obj;
                if (y5aVar.U1 instanceof s8d) {
                    k61 k61Var2 = y5aVar.b2;
                    if (!k61Var2.U) {
                        k61Var2.setLoading(true);
                        y5aVar.U0((s8d) y5aVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                Runnable runnable = ((t6a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                c8a c8aVar = (c8a) obj;
                xk xkVar = c8aVar.x1.a;
                xk xkVar2 = xk.b;
                if (xkVar == xkVar2) {
                    xkVar2 = xk.a;
                }
                c8aVar.z0(wk.j(0L, xkVar2), true, false, true);
                c8aVar.l1.setText("");
                return;
        }
    }
}
