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
public final class pz8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public pz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        qhe qheVar;
        jn0 jn0Var;
        j0a j0aVar;
        byte b = this.a;
        lrf lrfVar = null;
        lrfVar = null;
        lrfVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                mz8 mz8Var = (mz8) ((qz8) obj);
                sz8 sz8Var = mz8Var.e.s;
                rz8 rz8Var = (rz8) mz8Var.getTag(2131296587);
                if (rz8Var.b.size() > 15) {
                    boolean z = rz8Var.e;
                    rz8Var.e = !z;
                    if (!z) {
                        rz8Var.f = 10;
                    }
                    sz8Var.z0(mz8Var);
                    sz8Var.l1.X(true);
                    return;
                }
                return;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((j29) obj).n2, null, "profile", null);
                return;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                t29 t29Var = (t29) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                t29 t29Var2 = premiumPreviewFragment.f;
                if (t29Var2 != null && (tL_premiumSubscriptionOption = t29Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = vk0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        lrfVar = obj2;
                    } else {
                        po6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, t29Var, "settings", lrfVar);
                return;
            case 3:
                final w29 w29Var = (w29) obj;
                p8 p8Var = w29Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = w29Var.L2;
                    qhe qheVar2 = new qhe() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            w29 w29Var2 = w29Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    w29Var2.K2.b(false);
                                    w29Var2.dismiss();
                                    an.i3(new u29(w29Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    w29Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj3, (FrameLayout) w29Var2.b, w29Var2.K0, new u29(w29Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    qhe qheVar3 = new qhe() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            w29 w29Var2 = w29Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    w29Var2.K2.b(false);
                                    w29Var2.dismiss();
                                    an.i3(new u29(w29Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    w29Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj3, (FrameLayout) w29Var2.b, w29Var2.K0, new u29(w29Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = str2;
                    connectionsManager.sendRequest(tLMethod, new cq0(qheVar3, qheVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 4:
                ((z29) obj).dismiss();
                return;
            case 5:
                j39 j39Var = ((i39) obj).y;
                if (j39Var.r && (qheVar = j39Var.f) != null) {
                    qheVar.a(5);
                    return;
                }
                return;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((m49) obj).d;
                privacyControlActivity.showDialog(new w19((e) privacyControlActivity, 27, false));
                return;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                al2 al2Var = (al2) view;
                int intValue = ((Integer) al2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                al2Var.c(z2, true);
                return;
            case 8:
                y49 y49Var = (y49) obj;
                if (!y49Var.a) {
                    if (y49Var.y == 0 && y49Var.H) {
                        ((Activity) y49Var.getContext()).startActivityForResult(((MediaProjectionManager) y49Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        y49Var.a(false, true);
                        return;
                    }
                }
                return;
            case 9:
                sqe sqeVar = (sqe) obj;
                if (!sqeVar.a) {
                    if (sqeVar.x == 0) {
                        ((Activity) sqeVar.getContext()).startActivityForResult(((MediaProjectionManager) sqeVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        sqeVar.a(false, true);
                        return;
                    }
                }
                return;
            case 10:
                ((gd9) obj).dismiss();
                return;
            case 11:
                we9 we9Var = (we9) obj;
                ProxyListActivity proxyListActivity = we9Var.s;
                oxa oxaVar = we9Var.d;
                ?? eVar = new e(null);
                eVar.e = new iva[3];
                eVar.f = new xod[2];
                eVar.s = new xj9[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new ze9(eVar, (byte) 0);
                eVar.N = oxaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 12:
                ((og9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 13:
                ys9 ys9Var = (ys9) obj;
                z71 z71Var = ys9Var.s;
                if (z71Var.h0 && !z71Var.U) {
                    z71Var.setLoading(true);
                    zs9 zs9Var = ys9Var.w;
                    CharSequence text = ((TextView) ys9Var.h.b).getText();
                    byte[] bArr = ys9Var.d.option;
                    String charSequence = ys9Var.n.getText().toString();
                    int i = zs9.u1;
                    zs9Var.G0(text, bArr, charSequence);
                    return;
                }
                return;
            case 14:
                xs9 xs9Var = (xs9) ((dr0) obj).e;
                if (xs9Var != null) {
                    xs9Var.run();
                    return;
                }
                return;
            case 15:
                ww9 ww9Var = (ww9) obj;
                dz9 dz9Var = ww9Var.h;
                if (dz9Var != null && (jn0Var = ww9Var.f) != null) {
                    uz9 uz9Var = dz9Var.a;
                    if (uz9.C3(jn0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        uz9Var.j3.O(true);
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                l0a l0aVar = (l0a) obj;
                jn0 jn0Var2 = l0aVar.a;
                if (jn0Var2 != null && (j0aVar = l0aVar.K) != null) {
                    ((qz9) j0aVar).a.s3.f0(jn0Var2);
                    return;
                }
                return;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    cba cbaVar = saveToGallerySettingsActivity.c;
                    l.put(cbaVar.d, cbaVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 18:
                ((ica) obj).onBackPressed();
                return;
            case 19:
                ((s74) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 20:
                ((zp5) obj).dismiss();
                return;
            case 21:
                yda ydaVar = (yda) ((zc) obj).d;
                Activity activity = ydaVar.J;
                e eVar2 = ydaVar.K;
                int i2 = n91.l1;
                if (eVar2 != null && activity != null) {
                    final n91 n91Var = new n91((byte) 1, activity, false);
                    n91Var.x0 = false;
                    n91Var.w0 = false;
                    int i3 = ord.X5;
                    n91Var.G(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(ord.d0(ord.u0(ord.c6, n91Var.K0), 1, -1));
                    qsd.s(imageView, ord.sj, n91Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231318);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            n91 n91Var2 = n91Var;
                            switch (b2) {
                                case 0:
                                    n91Var2.dismiss();
                                    return;
                                default:
                                    n91Var2.dismiss();
                                    cx3 q = cx3.q(n91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new yw3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = an.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, tzg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    imb imbVar = new imb(activity, n91Var.a);
                    imbVar.setStickerNum(9);
                    imbVar.getImageReceiver().L(1);
                    linearLayout.addView(imbVar, tzg.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = ord.d5;
                    qsd.X(textView, i4, null);
                    sw2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, tzg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(qo6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, tzg.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(an.o());
                    textView3.setText(qo6.M0(2131748336, null));
                    qsd.X(textView3, ord.Bi, null);
                    int M2 = an.M(8.0f);
                    int i5 = ord.xi;
                    int v0 = ord.v0(null, i5, false);
                    int p = gr2.p(ord.v0(null, i3, false), 120);
                    e4a h0 = ord.h0(M2, M2, M2, M2, v0, p, p);
                    msd M3 = qsd.M(i5);
                    msd g = qsd.g(i3, 120);
                    textView3.setBackground(h0);
                    qsd.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, tzg.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(an.o());
                    textView4.setText(qo6.M0(2131752016, null));
                    qsd.X(textView4, i5, null);
                    int M4 = an.M(8.0f);
                    int p2 = gr2.p(ord.v0(null, i5, false), 120);
                    e4a h02 = ord.h0(M4, M4, M4, M4, 0, p2, p2);
                    msd g2 = qsd.g(i5, 120);
                    textView4.setBackground(h02);
                    qsd.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, tzg.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    n91Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new qk3(n91Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            n91 n91Var2 = n91Var;
                            switch (b2) {
                                case 0:
                                    n91Var2.dismiss();
                                    return;
                                default:
                                    n91Var2.dismiss();
                                    cx3 q = cx3.q(n91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new yw3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    n91Var.show();
                    return;
                }
                return;
            case 22:
                ad adVar = ((aea) obj).d;
                adVar.setText("");
                an.J3(adVar);
                return;
            case 23:
                new w19(((mea) obj).b, 24, true).show();
                return;
            case 24:
                ((kfa) obj).R(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                vh7 vh7Var = secretMediaViewer.j0;
                if (vh7Var != null) {
                    TLRPC.Message message = vh7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ns5 ns5Var = secretMediaViewer.r;
                        if (ns5Var.c0) {
                            ns5Var.f(true);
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
                ((hx0) obj).finishFragment();
                return;
            case 27:
                gka gkaVar = (gka) obj;
                if (gkaVar.U1 instanceof TLRPC.User) {
                    z71 z71Var2 = gkaVar.b2;
                    if (!z71Var2.U) {
                        z71Var2.setLoading(true);
                        gkaVar.U0((TLRPC.User) gkaVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                Runnable runnable = ((bla) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                mma mmaVar = (mma) obj;
                il ilVar = mmaVar.x1.a;
                il ilVar2 = il.b;
                if (ilVar == ilVar2) {
                    ilVar2 = il.a;
                }
                mmaVar.A0(hl.j(0L, ilVar2), true, false, true);
                mmaVar.l1.setText("");
                return;
        }
    }
}
