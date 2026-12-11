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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class mt8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public mt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xkc xkcVar;
        wl0 wl0Var;
        rq9 rq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                final pt8 pt8Var = (pt8) obj;
                p8 p8Var = pt8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str = pt8Var.I2;
                    xkc xkcVar2 = new xkc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            pt8 pt8Var2 = pt8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    pt8Var2.H2.b(false);
                                    pt8Var2.dismiss();
                                    am.g3(new nt8(pt8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    pt8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) pt8Var2.b, pt8Var2.H0, new nt8(pt8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    xkc xkcVar3 = new xkc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            pt8 pt8Var2 = pt8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    pt8Var2.H2.b(false);
                                    pt8Var2.dismiss();
                                    am.g3(new nt8(pt8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    pt8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) pt8Var2.b, pt8Var2.H0, new nt8(pt8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(xkcVar3, xkcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 1:
                ((st8) obj).dismiss();
                return;
            case 2:
                bu8 bu8Var = ((au8) obj).y;
                if (bu8Var.r && (xkcVar = bu8Var.f) != null) {
                    xkcVar.a(5);
                    return;
                }
                return;
            case 3:
                PrivacyControlActivity privacyControlActivity = ((gv8) obj).d;
                privacyControlActivity.showDialog(new os8((e) privacyControlActivity, 27, false));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ri2 ri2Var = (ri2) view;
                int intValue = ((Integer) ri2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                ri2Var.c(z, true);
                return;
            case 5:
                sv8 sv8Var = (sv8) obj;
                if (!sv8Var.a) {
                    if (sv8Var.y == 0 && sv8Var.E) {
                        ((Activity) sv8Var.getContext()).startActivityForResult(((MediaProjectionManager) sv8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        sv8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                psc pscVar = (psc) obj;
                if (!pscVar.a) {
                    if (pscVar.x == 0) {
                        ((Activity) pscVar.getContext()).startActivityForResult(((MediaProjectionManager) pscVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        pscVar.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                ((s39) obj).dismiss();
                return;
            case 8:
                i59 i59Var = (i59) obj;
                ProxyListActivity proxyListActivity = i59Var.s;
                tma tmaVar = i59Var.d;
                ?? eVar = new e(null);
                eVar.e = new mka[3];
                eVar.f = new rtb[2];
                eVar.s = new ga9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new l59(eVar, (byte) 0);
                eVar.K = tmaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 9:
                ((y69) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 10:
                jj9 jj9Var = (jj9) obj;
                l61 l61Var = jj9Var.s;
                if (l61Var.e0 && !l61Var.R) {
                    l61Var.setLoading(true);
                    kj9 kj9Var = jj9Var.w;
                    CharSequence text = ((TextView) jj9Var.h.b).getText();
                    byte[] bArr = jj9Var.d.option;
                    String charSequence = jj9Var.n.getText().toString();
                    int i = kj9.r1;
                    kj9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 11:
                gj9 gj9Var = (gj9) ((sp0) obj).e;
                if (gj9Var != null) {
                    gj9Var.run();
                    return;
                }
                return;
            case 12:
                bl9 bl9Var = (bl9) obj;
                sk9 sk9Var = bl9Var.d;
                if (!bl9Var.i0() && TextUtils.isEmpty(sk9Var.c)) {
                    sk9Var.s = sk9Var.g();
                    sk9Var.t = sk9Var.h();
                    sk9Var.u = true;
                } else {
                    sk9Var.j();
                }
                bl9Var.d0();
                return;
            case 13:
                dn9 dn9Var = (dn9) obj;
                kp9 kp9Var = dn9Var.h;
                if (kp9Var != null && (wl0Var = dn9Var.f) != null) {
                    cq9 cq9Var = kp9Var.a;
                    if (cq9.A3(wl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                        oo9 oo9Var = cq9Var.S3;
                        if (oo9Var != null) {
                            oo9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        cq9Var.h3.O(true);
                        oo9 oo9Var2 = cq9Var.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                tq9 tq9Var = (tq9) obj;
                wl0 wl0Var2 = tq9Var.a;
                if (wl0Var2 != null && (rq9Var = tq9Var.H) != null) {
                    ((yp9) rq9Var).a.q3.v(wl0Var2);
                    return;
                }
                return;
            case 15:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    w0a w0aVar = saveToGallerySettingsActivity.c;
                    l.put(w0aVar.d, w0aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 16:
                ((a2a) obj).onBackPressed();
                return;
            case 17:
                ((g34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 18:
                ((jj5) obj).dismiss();
                return;
            case 19:
                p3a p3aVar = (p3a) ((wy0) obj).d;
                Activity activity = p3aVar.G;
                e eVar2 = p3aVar.H;
                int i2 = z71.i1;
                if (eVar2 != null && activity != null) {
                    final z71 z71Var = new z71((byte) 1, activity, false);
                    z71Var.u0 = false;
                    z71Var.t0 = false;
                    int i3 = jwb.d6;
                    z71Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, z71Var.H0), 1, -1));
                    hxb.s(imageView, jwb.yj, z71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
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
                                    us3 q = us3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new qs3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = am.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, b1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    hbb hbbVar = new hbb(activity, z71Var.a);
                    hbbVar.setStickerNum(9);
                    hbbVar.getImageReceiver().M(1);
                    linearLayout.addView(hbbVar, b1f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = jwb.j5;
                    hxb.X(textView, i4, null);
                    ku2.q(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, b1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    hxb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(jh6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, b1f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(am.o());
                    textView3.setText(jh6.M0(2131748424, null));
                    hxb.X(textView3, jwb.Hi, null);
                    int M2 = am.M(8.0f);
                    int i5 = jwb.Di;
                    int x0 = jwb.x0(null, i5, false);
                    int o = vo2.o(jwb.x0(null, i3, false), 120);
                    pg0 i0 = jwb.i0(M2, M2, M2, M2, x0, o, o);
                    dxb M3 = hxb.M(i5);
                    dxb g = hxb.g(i3, 120);
                    textView3.setBackground(i0);
                    hxb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, b1f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(am.o());
                    textView4.setText(jh6.M0(2131752052, null));
                    hxb.X(textView4, i5, null);
                    int M4 = am.M(8.0f);
                    int o2 = vo2.o(jwb.x0(null, i5, false), 120);
                    pg0 i02 = jwb.i0(M4, M4, M4, M4, 0, o2, o2);
                    dxb g2 = hxb.g(i5, 120);
                    textView4.setBackground(i02);
                    hxb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, b1f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    z71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new sg3(z71Var, eVar2, (byte) 8));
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
                                    us3 q = us3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new qs3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    z71Var.show();
                    return;
                }
                return;
            case 20:
                gu0 gu0Var = ((r3a) obj).d;
                gu0Var.setText("");
                am.H3(gu0Var);
                return;
            case 21:
                new os8(((d4a) obj).b, 24, true).show();
                return;
            case 22:
                ((c5a) obj).Q(false);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                ca7 ca7Var = secretMediaViewer.g0;
                if (ca7Var != null) {
                    TLRPC.Message message = ca7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        xl5 xl5Var = secretMediaViewer.r;
                        if (xl5Var.W) {
                            xl5Var.f(true);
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
                ((zv0) obj).finishFragment();
                return;
            case 25:
                s9a s9aVar = (s9a) obj;
                if (s9aVar.R1 instanceof TLRPC.User) {
                    l61 l61Var2 = s9aVar.Y1;
                    if (!l61Var2.R) {
                        l61Var2.setLoading(true);
                        s9aVar.T0((TLRPC.User) s9aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                Runnable runnable = ((maa) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                yba ybaVar = (yba) obj;
                ik ikVar = ybaVar.u1.a;
                ik ikVar2 = ik.b;
                if (ikVar == ikVar2) {
                    ikVar2 = ik.a;
                }
                ybaVar.z0(hk.j(0L, ikVar2), true, false, true);
                ybaVar.i1.setText("");
                return;
            case 28:
                SessionsActivity sessionsActivity = ((ria) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        wb1.k0(sessionsActivity.getParentActivity(), 2, new pia(sessionsActivity));
                        return;
                    }
                }
                return;
            default:
                oma omaVar = (oma) ((ky3) obj).w;
                ArrayList arrayList = omaVar.s;
                if (!arrayList.isEmpty()) {
                    omaVar.r = TextUtils.join(" ", arrayList).toString();
                    omaVar.n = false;
                    omaVar.d();
                    omaVar.x = null;
                    if (omaVar.b != 0) {
                        omaVar.b = (byte) 0;
                        nma nmaVar = omaVar.I;
                        if (nmaVar != null) {
                            ((gj3) nmaVar).h(0);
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
