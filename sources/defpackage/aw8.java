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
import java.util.ArrayList;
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
public final class aw8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public aw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        cqc cqcVar;
        vl0 vl0Var;
        wt9 wt9Var;
        byte b = this.a;
        syd sydVar = null;
        sydVar = null;
        sydVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                jw8 jw8Var = (jw8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                jw8 jw8Var2 = premiumPreviewFragment.f;
                if (jw8Var2 != null && (tL_premiumSubscriptionOption = jw8Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = mj0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        sydVar = obj2;
                    } else {
                        vi6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.p0(premiumPreviewFragment, jw8Var, "settings", sydVar);
                return;
            case 1:
                final mw8 mw8Var = (mw8) obj;
                p8 p8Var = mw8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str2 = mw8Var.I2;
                    cqc cqcVar2 = new cqc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            mw8 mw8Var2 = mw8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    mw8Var2.H2.b(false);
                                    mw8Var2.dismiss();
                                    bm.h3(new kw8(mw8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    mw8Var2.H2.b(false);
                                    fo0.c((TLRPC.TL_error) obj3, (FrameLayout) mw8Var2.b, mw8Var2.H0, new kw8(mw8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    cqc cqcVar3 = new cqc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            mw8 mw8Var2 = mw8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    mw8Var2.H2.b(false);
                                    mw8Var2.dismiss();
                                    bm.h3(new kw8(mw8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    mw8Var2.H2.b(false);
                                    fo0.c((TLRPC.TL_error) obj3, (FrameLayout) mw8Var2.b, mw8Var2.H0, new kw8(mw8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                    TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                    tLMethod_payments_applyGiftCode.slug = str2;
                    connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new oo0(cqcVar3, cqcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 2:
                ((pw8) obj).dismiss();
                return;
            case 3:
                yw8 yw8Var = ((xw8) obj).y;
                if (yw8Var.r && (cqcVar = yw8Var.f) != null) {
                    cqcVar.a(5);
                    return;
                }
                return;
            case 4:
                PrivacyControlActivity privacyControlActivity = ((ay8) obj).d;
                privacyControlActivity.showDialog(new lv8((e) privacyControlActivity, 27, false));
                return;
            case 5:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                dj2Var.c(z, true);
                return;
            case 6:
                my8 my8Var = (my8) obj;
                if (!my8Var.a) {
                    if (my8Var.y == 0 && my8Var.E) {
                        ((Activity) my8Var.getContext()).startActivityForResult(((MediaProjectionManager) my8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        my8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                byc bycVar = (byc) obj;
                if (!bycVar.a) {
                    if (bycVar.x == 0) {
                        ((Activity) bycVar.getContext()).startActivityForResult(((MediaProjectionManager) bycVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        bycVar.a(false, true);
                        return;
                    }
                }
                return;
            case 8:
                ((u69) obj).dismiss();
                return;
            case 9:
                j89 j89Var = (j89) obj;
                ProxyListActivity proxyListActivity = j89Var.s;
                gqa gqaVar = j89Var.d;
                ?? eVar = new e(null);
                eVar.e = new aoa[3];
                eVar.f = new wxb[2];
                eVar.s = new jd9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new m89(eVar, (byte) 0);
                eVar.K = gqaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 10:
                ((aa9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 11:
                lm9 lm9Var = (lm9) obj;
                l61 l61Var = lm9Var.s;
                if (l61Var.e0 && !l61Var.R) {
                    l61Var.setLoading(true);
                    mm9 mm9Var = lm9Var.w;
                    CharSequence text = ((TextView) lm9Var.h.b).getText();
                    byte[] bArr = lm9Var.d.option;
                    String charSequence = lm9Var.n.getText().toString();
                    int i = mm9.r1;
                    mm9Var.G0(text, bArr, charSequence);
                    return;
                }
                return;
            case 12:
                jm9 jm9Var = (jm9) ((qp0) obj).e;
                if (jm9Var != null) {
                    jm9Var.run();
                    return;
                }
                return;
            case 13:
                jq9 jq9Var = (jq9) obj;
                qs9 qs9Var = jq9Var.h;
                if (qs9Var != null && (vl0Var = jq9Var.f) != null) {
                    ht9 ht9Var = qs9Var.a;
                    if (ht9.B3(vl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
                        wr9 wr9Var = ht9Var.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        ht9Var.g3.O(true);
                        wr9 wr9Var2 = ht9Var.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                yt9 yt9Var = (yt9) obj;
                vl0 vl0Var2 = yt9Var.a;
                if (vl0Var2 != null && (wt9Var = yt9Var.H) != null) {
                    ((dt9) wt9Var).a.p3.F(vl0Var2);
                    return;
                }
                return;
            case 15:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    b4a b4aVar = saveToGallerySettingsActivity.c;
                    l.put(b4aVar.d, b4aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 16:
                ((g5a) obj).onBackPressed();
                return;
            case 17:
                ((w34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 18:
                ((uk5) obj).dismiss();
                return;
            case 19:
                w6a w6aVar = (w6a) ((sy0) obj).d;
                Activity activity = w6aVar.G;
                e eVar2 = w6aVar.H;
                int i2 = z71.i1;
                if (eVar2 != null && activity != null) {
                    final z71 z71Var = new z71((byte) 1, activity, false);
                    z71Var.u0 = false;
                    z71Var.t0 = false;
                    int i3 = p0c.X5;
                    z71Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(p0c.d0(p0c.u0(p0c.c6, z71Var.H0), 1, -1));
                    r1c.s(imageView, p0c.sj, z71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231317);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            z71 z71Var2 = z71Var;
                            switch (b2) {
                                case 0:
                                    z71Var2.dismiss();
                                    return;
                                default:
                                    z71Var2.dismiss();
                                    ot3 q = ot3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(313, new Object[0]);
                                    q.getMessagesStorage().a.b(new kt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = bm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, n6f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    ueb uebVar = new ueb(activity, z71Var.a);
                    uebVar.setStickerNum(9);
                    uebVar.getImageReceiver().L(1);
                    linearLayout.addView(uebVar, n6f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = p0c.d5;
                    r1c.X(textView, i4, null);
                    xu2.p(20.0f, 1, 2131751302, textView, null);
                    linearLayout.addView(textView, n6f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    r1c.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(wi6.a0("DownloadedFilesMessage", null, 2131751301, new Object[0]));
                    linearLayout.addView(textView2, n6f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(wi6.M0(2131748366, null));
                    r1c.X(textView3, p0c.Bi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = p0c.xi;
                    int v0 = p0c.v0(null, i5, false);
                    int p = fp2.p(p0c.v0(null, i3, false), 120);
                    tx9 h0 = p0c.h0(M2, M2, M2, M2, v0, p, p);
                    n1c M3 = r1c.M(i5);
                    n1c g = r1c.g(i3, 120);
                    textView3.setBackground(h0);
                    r1c.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, n6f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(wi6.M0(2131752049, null));
                    r1c.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int p2 = fp2.p(p0c.v0(null, i5, false), 120);
                    tx9 h02 = p0c.h0(M4, M4, M4, M4, 0, p2, p2);
                    n1c g2 = r1c.g(i5, 120);
                    textView4.setBackground(h02);
                    r1c.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, n6f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    z71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new bh3(z71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            z71 z71Var2 = z71Var;
                            switch (b2) {
                                case 0:
                                    z71Var2.dismiss();
                                    return;
                                default:
                                    z71Var2.dismiss();
                                    ot3 q = ot3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(313, new Object[0]);
                                    q.getMessagesStorage().a.b(new kt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    z71Var.show();
                    return;
                }
                return;
            case 20:
                cu0 cu0Var = ((y6a) obj).d;
                cu0Var.setText("");
                bm.I3(cu0Var);
                return;
            case 21:
                new lv8(((k7a) obj).b, 24, true).show();
                return;
            case 22:
                ((i8a) obj).R(false);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                fc7 fc7Var = secretMediaViewer.g0;
                if (fc7Var != null) {
                    TLRPC.Message message = fc7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        in5 in5Var = secretMediaViewer.r;
                        if (in5Var.W) {
                            in5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((vv0) obj).finishFragment();
                return;
            case 25:
                yca ycaVar = (yca) obj;
                if (ycaVar.R1 instanceof TLRPC.User) {
                    l61 l61Var2 = ycaVar.Y1;
                    if (!l61Var2.R) {
                        l61Var2.setLoading(true);
                        ycaVar.U0((TLRPC.User) ycaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                Runnable runnable = ((sda) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                efa efaVar = (efa) obj;
                jk jkVar = efaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                efaVar.A0(ik.j(0L, jkVar2), true, false, true);
                efaVar.i1.setText("");
                return;
            case 28:
                SessionsActivity sessionsActivity = ((ema) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        wb1.j0(sessionsActivity.getParentActivity(), 2, new cma(sessionsActivity));
                        return;
                    }
                }
                return;
            default:
                cqa cqaVar = (cqa) ((bz3) obj).w;
                ArrayList arrayList = cqaVar.s;
                if (!arrayList.isEmpty()) {
                    cqaVar.r = TextUtils.join(" ", arrayList).toString();
                    cqaVar.n = false;
                    cqaVar.d();
                    cqaVar.x = null;
                    if (cqaVar.b != 0) {
                        cqaVar.b = (byte) 0;
                        bqa bqaVar = cqaVar.I;
                        if (bqaVar != null) {
                            ((sj3) bqaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
