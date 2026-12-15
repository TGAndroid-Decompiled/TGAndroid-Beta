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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class mu8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public mu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        qmc qmcVar;
        wl0 wl0Var;
        vr9 vr9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                final pu8 pu8Var = (pu8) obj;
                p8 p8Var = pu8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str = pu8Var.I2;
                    qmc qmcVar2 = new qmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            pu8 pu8Var2 = pu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    pu8Var2.H2.b(false);
                                    pu8Var2.dismiss();
                                    bm.g3(new nu8(pu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    pu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) pu8Var2.b, pu8Var2.H0, new nu8(pu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    qmc qmcVar3 = new qmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            pu8 pu8Var2 = pu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    pu8Var2.H2.b(false);
                                    pu8Var2.dismiss();
                                    bm.g3(new nu8(pu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    pu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) pu8Var2.b, pu8Var2.H0, new nu8(pu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(qmcVar3, qmcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 1:
                ((su8) obj).dismiss();
                return;
            case 2:
                bv8 bv8Var = ((av8) obj).y;
                if (bv8Var.r && (qmcVar = bv8Var.f) != null) {
                    qmcVar.a(5);
                    return;
                }
                return;
            case 3:
                PrivacyControlActivity privacyControlActivity = ((fw8) obj).d;
                privacyControlActivity.showDialog(new ot8((e) privacyControlActivity, 27, false));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                dj2Var.c(z, true);
                return;
            case 5:
                rw8 rw8Var = (rw8) obj;
                if (!rw8Var.a) {
                    if (rw8Var.y == 0 && rw8Var.E) {
                        ((Activity) rw8Var.getContext()).startActivityForResult(((MediaProjectionManager) rw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        rw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                iuc iucVar = (iuc) obj;
                if (!iucVar.a) {
                    if (iucVar.x == 0) {
                        ((Activity) iucVar.getContext()).startActivityForResult(((MediaProjectionManager) iucVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        iucVar.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                ((u49) obj).dismiss();
                return;
            case 8:
                j69 j69Var = (j69) obj;
                ProxyListActivity proxyListActivity = j69Var.s;
                coa coaVar = j69Var.d;
                ?? eVar = new e(null);
                eVar.e = new wla[3];
                eVar.f = new fvb[2];
                eVar.s = new hb9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new m69(eVar, (byte) 0);
                eVar.K = coaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 9:
                ((z79) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 10:
                kk9 kk9Var = (kk9) obj;
                o61 o61Var = kk9Var.s;
                if (o61Var.e0 && !o61Var.R) {
                    o61Var.setLoading(true);
                    lk9 lk9Var = kk9Var.w;
                    CharSequence text = ((TextView) kk9Var.h.b).getText();
                    byte[] bArr = kk9Var.d.option;
                    String charSequence = kk9Var.n.getText().toString();
                    int i = lk9.r1;
                    lk9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 11:
                ik9 ik9Var = (ik9) ((sp0) obj).e;
                if (ik9Var != null) {
                    ik9Var.run();
                    return;
                }
                return;
            case 12:
                io9 io9Var = (io9) obj;
                pq9 pq9Var = io9Var.h;
                if (pq9Var != null && (wl0Var = io9Var.f) != null) {
                    gr9 gr9Var = pq9Var.a;
                    if (gr9.A3(wl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                        tp9 tp9Var = gr9Var.S3;
                        if (tp9Var != null) {
                            tp9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        gr9Var.h3.O(true);
                        tp9 tp9Var2 = gr9Var.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                xr9 xr9Var = (xr9) obj;
                wl0 wl0Var2 = xr9Var.a;
                if (wl0Var2 != null && (vr9Var = xr9Var.H) != null) {
                    ((cr9) vr9Var).a.q3.w(wl0Var2);
                    return;
                }
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    c2a c2aVar = saveToGallerySettingsActivity.c;
                    l.put(c2aVar.d, c2aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 15:
                ((g3a) obj).onBackPressed();
                return;
            case 16:
                ((u34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 17:
                ((ek5) obj).dismiss();
                return;
            case 18:
                u4a u4aVar = (u4a) ((wy0) obj).d;
                Activity activity = u4aVar.G;
                e eVar2 = u4aVar.H;
                int i2 = c81.i1;
                if (eVar2 != null && activity != null) {
                    final c81 c81Var = new c81((byte) 1, activity, false);
                    c81Var.u0 = false;
                    c81Var.t0 = false;
                    int i3 = vxb.X5;
                    c81Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(vxb.c0(vxb.u0(vxb.c6, c81Var.H0), 1, -1));
                    xyb.s(imageView, vxb.sj, c81Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c81 c81Var2 = c81Var;
                            switch (b2) {
                                case 0:
                                    c81Var2.dismiss();
                                    return;
                                default:
                                    c81Var2.dismiss();
                                    it3 q = it3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new et3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = bm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, x2f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    ucb ucbVar = new ucb(activity, c81Var.a);
                    ucbVar.setStickerNum(9);
                    ucbVar.getImageReceiver().M(1);
                    linearLayout.addView(ucbVar, x2f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = vxb.d5;
                    xyb.X(textView, i4, null);
                    zu2.p(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, x2f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    xyb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(fi6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, x2f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(fi6.M0(2131748415, null));
                    xyb.X(textView3, vxb.Bi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = vxb.xi;
                    int v0 = vxb.v0(null, i5, false);
                    int o = hp2.o(vxb.v0(null, i3, false), 120);
                    tv9 g0 = vxb.g0(M2, M2, M2, M2, v0, o, o);
                    tyb M3 = xyb.M(i5);
                    tyb g = xyb.g(i3, 120);
                    textView3.setBackground(g0);
                    xyb.j(textView3, g0, M3, g, null);
                    linearLayout.addView(textView3, x2f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(fi6.M0(2131752052, null));
                    xyb.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int o2 = hp2.o(vxb.v0(null, i5, false), 120);
                    tv9 g02 = vxb.g0(M4, M4, M4, M4, 0, o2, o2);
                    tyb g2 = xyb.g(i5, 120);
                    textView4.setBackground(g02);
                    xyb.j(textView4, g02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, x2f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    c81Var.N = nestedScrollView;
                    textView3.setOnClickListener(new eh3(c81Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c81 c81Var2 = c81Var;
                            switch (b2) {
                                case 0:
                                    c81Var2.dismiss();
                                    return;
                                default:
                                    c81Var2.dismiss();
                                    it3 q = it3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new et3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    c81Var.show();
                    return;
                }
                return;
            case 19:
                gu0 gu0Var = ((w4a) obj).d;
                gu0Var.setText("");
                bm.H3(gu0Var);
                return;
            case 20:
                new ot8(((i5a) obj).b, 24, true).show();
                return;
            case 21:
                ((g6a) obj).R(false);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                xa7 xa7Var = secretMediaViewer.g0;
                if (xa7Var != null) {
                    TLRPC.Message message = xa7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        sm5 sm5Var = secretMediaViewer.r;
                        if (sm5Var.W) {
                            sm5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                ((zv0) obj).finishFragment();
                return;
            case 24:
                xaa xaaVar = (xaa) obj;
                if (xaaVar.R1 instanceof TLRPC.User) {
                    o61 o61Var2 = xaaVar.Y1;
                    if (!o61Var2.R) {
                        o61Var2.setLoading(true);
                        xaaVar.T0((TLRPC.User) xaaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                Runnable runnable = ((rba) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 26:
                cda cdaVar = (cda) obj;
                jk jkVar = cdaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                cdaVar.z0(ik.j(0L, jkVar2), true, false, true);
                cdaVar.i1.setText("");
                return;
            case 27:
                SessionsActivity sessionsActivity = ((bka) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        zb1.k0(sessionsActivity.getParentActivity(), 2, new zja(sessionsActivity));
                        return;
                    }
                }
                return;
            case 28:
                yna ynaVar = (yna) ((yy3) obj).w;
                ArrayList arrayList = ynaVar.s;
                if (!arrayList.isEmpty()) {
                    ynaVar.r = TextUtils.join(" ", arrayList).toString();
                    ynaVar.n = false;
                    ynaVar.d();
                    ynaVar.x = null;
                    if (ynaVar.b != 0) {
                        ynaVar.b = (byte) 0;
                        xna xnaVar = ynaVar.I;
                        if (xnaVar != null) {
                            ((sj3) xnaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar3 = ((xqa) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).o();
                    return;
                }
                return;
        }
    }
}
