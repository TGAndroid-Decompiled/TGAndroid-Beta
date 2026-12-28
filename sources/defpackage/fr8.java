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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
public final class fr8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public fr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        dkc dkcVar;
        d8f d8fVar;
        nm0 nm0Var;
        br9 br9Var;
        byte b = this.a;
        thg thgVar = null;
        thgVar = null;
        thgVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                cr8 cr8Var = (cr8) ((gr8) obj);
                ir8 ir8Var = cr8Var.e.s;
                hr8 hr8Var = (hr8) cr8Var.getTag(2131296587);
                if (hr8Var.b.size() > 15) {
                    boolean z = hr8Var.e;
                    hr8Var.e = !z;
                    if (!z) {
                        hr8Var.f = 10;
                    }
                    ir8Var.z0(cr8Var);
                    ir8Var.l1.X(true);
                    return;
                }
                return;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((xt8) obj).n2, null, "profile", null);
                return;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                hu8 hu8Var = (hu8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                hu8 hu8Var2 = premiumPreviewFragment.f;
                if (hu8Var2 != null && (dkcVar = hu8Var2.a) != null && dkcVar.transaction != null) {
                    String str = ck0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        thgVar = obj2;
                    } else {
                        ji6.l("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, hu8Var, "settings", thgVar);
                return;
            case 3:
                final ku8 ku8Var = (ku8) obj;
                n8 n8Var = ku8Var.K2;
                if (!n8Var.a.U) {
                    n8Var.b(true);
                    String str2 = ku8Var.L2;
                    d8f d8fVar2 = new d8f() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            ku8 ku8Var2 = ku8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    ku8Var2.K2.b(false);
                                    ku8Var2.dismiss();
                                    nm.i3(new iu8(ku8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    ku8Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) ku8Var2.b, ku8Var2.K0, new iu8(ku8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    d8f d8fVar3 = new d8f() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            ku8 ku8Var2 = ku8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    ku8Var2.K2.b(false);
                                    ku8Var2.dismiss();
                                    nm.i3(new iu8(ku8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    ku8Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) ku8Var2.b, ku8Var2.K0, new iu8(ku8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = str2;
                    connectionsManager.sendRequest(tLMethod, new ep0(d8fVar3, d8fVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 4:
                ((mu8) obj).dismiss();
                return;
            case 5:
                wu8 wu8Var = ((vu8) obj).y;
                if (wu8Var.r && (d8fVar = wu8Var.f) != null) {
                    d8fVar.a(5);
                    return;
                }
                return;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((aw8) obj).d;
                privacyControlActivity.showDialog(new lt8((e) privacyControlActivity, 27, false));
                return;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ni2 ni2Var = (ni2) view;
                int intValue = ((Integer) ni2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                ni2Var.c(z2, true);
                return;
            case 8:
                lw8 lw8Var = (lw8) obj;
                if (!lw8Var.a) {
                    if (lw8Var.y == 0 && lw8Var.H) {
                        ((Activity) lw8Var.getContext()).startActivityForResult(((MediaProjectionManager) lw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        lw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 9:
                hhf hhfVar = (hhf) obj;
                if (!hhfVar.a) {
                    if (hhfVar.x == 0) {
                        ((Activity) hhfVar.getContext()).startActivityForResult(((MediaProjectionManager) hhfVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        hhfVar.a(false, true);
                        return;
                    }
                }
                return;
            case 10:
                ((j49) obj).dismiss();
                return;
            case 11:
                w59 w59Var = (w59) obj;
                ProxyListActivity proxyListActivity = w59Var.s;
                ena enaVar = w59Var.d;
                ?? eVar = new e(null);
                eVar.e = new yka[3];
                eVar.f = new jge[2];
                eVar.s = new wa9[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new z59(eVar, (byte) 0);
                eVar.N = enaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 12:
                ((o79) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 13:
                tj9 tj9Var = (tj9) obj;
                v61 v61Var = tj9Var.s;
                if (v61Var.h0 && !v61Var.U) {
                    v61Var.setLoading(true);
                    uj9 uj9Var = tj9Var.w;
                    CharSequence text = ((TextView) tj9Var.h.b).getText();
                    byte[] bArr = tj9Var.d.option;
                    String charSequence = tj9Var.n.getText().toString();
                    int i = uj9.u1;
                    uj9Var.G0(text, bArr, charSequence);
                    return;
                }
                return;
            case 14:
                sj9 sj9Var = (sj9) ((fq0) obj).e;
                if (sj9Var != null) {
                    sj9Var.run();
                    return;
                }
                return;
            case 15:
                rn9 rn9Var = (rn9) obj;
                vp9 vp9Var = rn9Var.h;
                if (vp9Var != null && (nm0Var = rn9Var.f) != null) {
                    mq9 mq9Var = vp9Var.a;
                    if (mq9.C3(nm0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
                        bp9 bp9Var = mq9Var.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        mq9Var.j3.O(true);
                        bp9 bp9Var2 = mq9Var.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                dr9 dr9Var = (dr9) obj;
                nm0 nm0Var2 = dr9Var.a;
                if (nm0Var2 != null && (br9Var = dr9Var.K) != null) {
                    ((iq9) br9Var).a.s3.P(nm0Var2);
                    return;
                }
                return;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    m1a m1aVar = saveToGallerySettingsActivity.c;
                    l.put(m1aVar.d, m1aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 18:
                ((q2a) obj).onBackPressed();
                return;
            case 19:
                ((d44) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 20:
                ((lk5) obj).dismiss();
                return;
            case 21:
                e4a e4aVar = (e4a) ((vc) obj).d;
                Activity activity = e4aVar.J;
                e eVar2 = e4aVar.K;
                int i2 = i81.l1;
                if (eVar2 != null && activity != null) {
                    final i81 i81Var = new i81((byte) 1, activity, false);
                    i81Var.x0 = false;
                    i81Var.w0 = false;
                    int i3 = aje.X5;
                    i81Var.F(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(aje.d0(aje.u0(aje.c6, i81Var.K0), 1, -1));
                    cke.s(imageView, aje.sj, i81Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231318);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            i81 i81Var2 = i81Var;
                            switch (b2) {
                                case 0:
                                    i81Var2.dismiss();
                                    return;
                                default:
                                    i81Var2.dismiss();
                                    au3 q = au3.q(i81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new wt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = nm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, nqh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    abb abbVar = new abb(activity, i81Var.a);
                    abbVar.setStickerNum(9);
                    abbVar.getImageReceiver().L(1);
                    linearLayout.addView(abbVar, nqh.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = aje.d5;
                    cke.X(textView, i4, null);
                    du2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, nqh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    cke.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ki6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, nqh.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(nm.o());
                    textView3.setText(ki6.M0(2131748336, null));
                    cke.X(textView3, aje.Bi, null);
                    int M2 = nm.M(8.0f);
                    int i5 = aje.xi;
                    int v0 = aje.v0(null, i5, false);
                    int p = ro2.p(aje.v0(null, i3, false), 120);
                    wu9 h0 = aje.h0(M2, M2, M2, M2, v0, p, p);
                    yje M3 = cke.M(i5);
                    yje g = cke.g(i3, 120);
                    textView3.setBackground(h0);
                    cke.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, nqh.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(nm.o());
                    textView4.setText(ki6.M0(2131752016, null));
                    cke.X(textView4, i5, null);
                    int M4 = nm.M(8.0f);
                    int p2 = ro2.p(aje.v0(null, i5, false), 120);
                    wu9 h02 = aje.h0(M4, M4, M4, M4, 0, p2, p2);
                    yje g2 = cke.g(i5, 120);
                    textView4.setBackground(h02);
                    cke.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, nqh.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    i81Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new uh3(i81Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            i81 i81Var2 = i81Var;
                            switch (b2) {
                                case 0:
                                    i81Var2.dismiss();
                                    return;
                                default:
                                    i81Var2.dismiss();
                                    au3 q = au3.q(i81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new wt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    i81Var.show();
                    return;
                }
                return;
            case 22:
                wc wcVar = ((g4a) obj).d;
                wcVar.setText("");
                nm.J3(wcVar);
                return;
            case 23:
                new lt8(((r4a) obj).b, 24, true).show();
                return;
            case 24:
                ((p5a) obj).R(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                xa7 xa7Var = secretMediaViewer.j0;
                if (xa7Var != null) {
                    TLRPC.Message message = xa7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ym5 ym5Var = secretMediaViewer.r;
                        if (ym5Var.c0) {
                            ym5Var.f(true);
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
                ((hw0) obj).finishFragment();
                return;
            case 27:
                daa daaVar = (daa) obj;
                if (daaVar.U1 instanceof qzc) {
                    v61 v61Var2 = daaVar.b2;
                    if (!v61Var2.U) {
                        v61Var2.setLoading(true);
                        daaVar.U0((qzc) daaVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                Runnable runnable = ((zaa) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                kca kcaVar = (kca) obj;
                vk vkVar = kcaVar.x1.a;
                vk vkVar2 = vk.b;
                if (vkVar == vkVar2) {
                    vkVar2 = vk.a;
                }
                kcaVar.A0(uk.j(0L, vkVar2), true, false, true);
                kcaVar.l1.setText("");
                return;
        }
    }
}
