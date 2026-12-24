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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_payments_applyGiftCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class h29 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public h29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        kyc kycVar;
        nn0 nn0Var;
        q0a q0aVar;
        byte b = this.a;
        e8e e8eVar = null;
        e8eVar = null;
        e8eVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((n29) obj).n2, null, "profile", null);
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                x29 x29Var = (x29) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                x29 x29Var2 = premiumPreviewFragment.f;
                if (x29Var2 != null && (tL_premiumSubscriptionOption = x29Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = yk0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        e8eVar = obj2;
                    } else {
                        wo6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, x29Var, "settings", e8eVar);
                return;
            case 2:
                final a39 a39Var = (a39) obj;
                p8 p8Var = a39Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = a39Var.L2;
                    kyc kycVar2 = new kyc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            a39 a39Var2 = a39Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    a39Var2.K2.b(false);
                                    a39Var2.dismiss();
                                    cn.h3(new y29(a39Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    a39Var2.K2.b(false);
                                    xp0.c((TLRPC.TL_error) obj3, (FrameLayout) a39Var2.b, a39Var2.K0, new y29(a39Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    kyc kycVar3 = new kyc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            a39 a39Var2 = a39Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    a39Var2.K2.b(false);
                                    a39Var2.dismiss();
                                    cn.h3(new y29(a39Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    a39Var2.K2.b(false);
                                    xp0.c((TLRPC.TL_error) obj3, (FrameLayout) a39Var2.b, a39Var2.K0, new y29(a39Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                    TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                    tLMethod_payments_applyGiftCode.slug = str2;
                    connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new gq0(kycVar3, kycVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 3:
                ((d39) obj).dismiss();
                return;
            case 4:
                n39 n39Var = ((m39) obj).y;
                if (n39Var.r && (kycVar = n39Var.f) != null) {
                    kycVar.a(5);
                    return;
                }
                return;
            case 5:
                PrivacyControlActivity privacyControlActivity = ((r49) obj).d;
                privacyControlActivity.showDialog(new z19((e) privacyControlActivity, 27, false));
                return;
            case 6:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                jl2 jl2Var = (jl2) view;
                int intValue = ((Integer) jl2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                jl2Var.c(z, true);
                return;
            case 7:
                d59 d59Var = (d59) obj;
                if (!d59Var.a) {
                    if (d59Var.y == 0 && d59Var.H) {
                        ((Activity) d59Var.getContext()).startActivityForResult(((MediaProjectionManager) d59Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        d59Var.a(false, true);
                        return;
                    }
                }
                return;
            case 8:
                l7d l7dVar = (l7d) obj;
                if (!l7dVar.a) {
                    if (l7dVar.x == 0) {
                        ((Activity) l7dVar.getContext()).startActivityForResult(((MediaProjectionManager) l7dVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        l7dVar.a(false, true);
                        return;
                    }
                }
                return;
            case 9:
                ((kd9) obj).dismiss();
                return;
            case 10:
                ze9 ze9Var = (ze9) obj;
                ProxyListActivity proxyListActivity = ze9Var.s;
                xxa xxaVar = ze9Var.d;
                ?? eVar = new e(null);
                eVar.e = new qva[3];
                eVar.f = new s5c[2];
                eVar.s = new ck9[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new cf9(eVar, (byte) 0);
                eVar.N = xxaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 11:
                ((tg9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 12:
                ft9 ft9Var = (ft9) obj;
                f81 f81Var = ft9Var.s;
                if (f81Var.h0 && !f81Var.U) {
                    f81Var.setLoading(true);
                    gt9 gt9Var = ft9Var.w;
                    CharSequence text = ((TextView) ft9Var.h.b).getText();
                    byte[] bArr = ft9Var.d.option;
                    String charSequence = ft9Var.n.getText().toString();
                    int i = gt9.u1;
                    gt9Var.G0(text, bArr, charSequence);
                    return;
                }
                return;
            case 13:
                dt9 dt9Var = (dt9) ((ir0) obj).e;
                if (dt9Var != null) {
                    dt9Var.run();
                    return;
                }
                return;
            case 14:
                dx9 dx9Var = (dx9) obj;
                kz9 kz9Var = dx9Var.h;
                if (kz9Var != null && (nn0Var = dx9Var.f) != null) {
                    b0a b0aVar = kz9Var.a;
                    if (b0a.B3(nn0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nn0Var.b;
                        py9 py9Var = b0aVar.U3;
                        if (py9Var != null) {
                            py9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        b0aVar.j3.O(true);
                        py9 py9Var2 = b0aVar.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                s0a s0aVar = (s0a) obj;
                nn0 nn0Var2 = s0aVar.a;
                if (nn0Var2 != null && (q0aVar = s0aVar.K) != null) {
                    ((xz9) q0aVar).a.s3.G(nn0Var2);
                    return;
                }
                return;
            case 16:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    kba kbaVar = saveToGallerySettingsActivity.c;
                    l.put(kbaVar.d, kbaVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 17:
                ((qca) obj).onBackPressed();
                return;
            case 18:
                ((y74) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 19:
                ((iq5) obj).dismiss();
                return;
            case 20:
                gea geaVar = (gea) ((j01) obj).d;
                Activity activity = geaVar.J;
                e eVar2 = geaVar.K;
                int i2 = t91.l1;
                if (eVar2 != null && activity != null) {
                    final t91 t91Var = new t91((byte) 1, activity, false);
                    t91Var.x0 = false;
                    t91Var.w0 = false;
                    int i3 = l8c.X5;
                    t91Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(l8c.d0(l8c.u0(l8c.c6, t91Var.K0), 1, -1));
                    n9c.s(imageView, l8c.sj, t91Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231318);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            t91 t91Var2 = t91Var;
                            switch (b2) {
                                case 0:
                                    t91Var2.dismiss();
                                    return;
                                default:
                                    t91Var2.dismiss();
                                    ix3 q = ix3.q(t91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new ex3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = cn.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, mgf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    pmb pmbVar = new pmb(activity, t91Var.a);
                    pmbVar.setStickerNum(9);
                    pmbVar.getImageReceiver().L(1);
                    linearLayout.addView(pmbVar, mgf.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = l8c.d5;
                    n9c.X(textView, i4, null);
                    ax2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, mgf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    n9c.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(xo6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, mgf.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(cn.o());
                    textView3.setText(xo6.M0(2131748333, null));
                    n9c.X(textView3, l8c.Bi, null);
                    int M2 = cn.M(8.0f);
                    int i5 = l8c.xi;
                    int v0 = l8c.v0(null, i5, false);
                    int p = or2.p(l8c.v0(null, i3, false), 120);
                    l4a h0 = l8c.h0(M2, M2, M2, M2, v0, p, p);
                    j9c M3 = n9c.M(i5);
                    j9c g = n9c.g(i3, 120);
                    textView3.setBackground(h0);
                    n9c.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, mgf.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(cn.o());
                    textView4.setText(xo6.M0(2131752016, null));
                    n9c.X(textView4, i5, null);
                    int M4 = cn.M(8.0f);
                    int p2 = or2.p(l8c.v0(null, i5, false), 120);
                    l4a h02 = l8c.h0(M4, M4, M4, M4, 0, p2, p2);
                    j9c g2 = n9c.g(i5, 120);
                    textView4.setBackground(h02);
                    n9c.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, mgf.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    t91Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new yk3(t91Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            t91 t91Var2 = t91Var;
                            switch (b2) {
                                case 0:
                                    t91Var2.dismiss();
                                    return;
                                default:
                                    t91Var2.dismiss();
                                    ix3 q = ix3.q(t91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new ex3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    t91Var.show();
                    return;
                }
                return;
            case 21:
                ad adVar = ((iea) obj).d;
                adVar.setText("");
                cn.I3(adVar);
                return;
            case 22:
                new z19(((uea) obj).b, 24, true).show();
                return;
            case 23:
                ((sfa) obj).R(false);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                fi7 fi7Var = secretMediaViewer.j0;
                if (fi7Var != null) {
                    TLRPC.Message message = fi7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ws5 ws5Var = secretMediaViewer.r;
                        if (ws5Var.c0) {
                            ws5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 25:
                ((mx0) obj).finishFragment();
                return;
            case 26:
                nka nkaVar = (nka) obj;
                if (nkaVar.U1 instanceof TLRPC.User) {
                    f81 f81Var2 = nkaVar.b2;
                    if (!f81Var2.U) {
                        f81Var2.setLoading(true);
                        nkaVar.U0((TLRPC.User) nkaVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                Runnable runnable = ((jla) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 28:
                uma umaVar = (uma) obj;
                kl klVar = umaVar.x1.a;
                kl klVar2 = kl.b;
                if (klVar == klVar2) {
                    klVar2 = kl.a;
                }
                umaVar.A0(jl.j(0L, klVar2), true, false, true);
                umaVar.l1.setText("");
                return;
            default:
                SessionsActivity sessionsActivity = ((vta) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        pd1.q0(sessionsActivity.getParentActivity(), 2, new tta(sessionsActivity));
                        return;
                    }
                }
                return;
        }
    }
}
