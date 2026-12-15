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
public final class qu8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public qu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        zmc zmcVar;
        wl0 wl0Var;
        zr9 zr9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                final tu8 tu8Var = (tu8) obj;
                p8 p8Var = tu8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str = tu8Var.I2;
                    zmc zmcVar2 = new zmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            tu8 tu8Var2 = tu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    tu8Var2.H2.b(false);
                                    tu8Var2.dismiss();
                                    bm.g3(new ru8(tu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    tu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) tu8Var2.b, tu8Var2.H0, new ru8(tu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    zmc zmcVar3 = new zmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            tu8 tu8Var2 = tu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    tu8Var2.H2.b(false);
                                    tu8Var2.dismiss();
                                    bm.g3(new ru8(tu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    tu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) tu8Var2.b, tu8Var2.H0, new ru8(tu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(glc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(zmcVar3, zmcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 1:
                ((wu8) obj).dismiss();
                return;
            case 2:
                fv8 fv8Var = ((ev8) obj).y;
                if (fv8Var.r && (zmcVar = fv8Var.f) != null) {
                    zmcVar.a(5);
                    return;
                }
                return;
            case 3:
                PrivacyControlActivity privacyControlActivity = ((jw8) obj).d;
                privacyControlActivity.showDialog(new st8((e) privacyControlActivity, 27, false));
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
                vw8 vw8Var = (vw8) obj;
                if (!vw8Var.a) {
                    if (vw8Var.y == 0 && vw8Var.E) {
                        ((Activity) vw8Var.getContext()).startActivityForResult(((MediaProjectionManager) vw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        vw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                suc sucVar = (suc) obj;
                if (!sucVar.a) {
                    if (sucVar.x == 0) {
                        ((Activity) sucVar.getContext()).startActivityForResult(((MediaProjectionManager) sucVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        sucVar.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                ((y49) obj).dismiss();
                return;
            case 8:
                n69 n69Var = (n69) obj;
                ProxyListActivity proxyListActivity = n69Var.s;
                goa goaVar = n69Var.d;
                ?? eVar = new e(null);
                eVar.e = new ama[3];
                eVar.f = new ovb[2];
                eVar.s = new lb9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new q69(eVar, (byte) 0);
                eVar.K = goaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 9:
                ((d89) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 10:
                ok9 ok9Var = (ok9) obj;
                o61 o61Var = ok9Var.s;
                if (o61Var.e0 && !o61Var.R) {
                    o61Var.setLoading(true);
                    pk9 pk9Var = ok9Var.w;
                    CharSequence text = ((TextView) ok9Var.h.b).getText();
                    byte[] bArr = ok9Var.d.option;
                    String charSequence = ok9Var.n.getText().toString();
                    int i = pk9.r1;
                    pk9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 11:
                mk9 mk9Var = (mk9) ((sp0) obj).e;
                if (mk9Var != null) {
                    mk9Var.run();
                    return;
                }
                return;
            case 12:
                mo9 mo9Var = (mo9) obj;
                tq9 tq9Var = mo9Var.h;
                if (tq9Var != null && (wl0Var = mo9Var.f) != null) {
                    kr9 kr9Var = tq9Var.a;
                    if (kr9.A3(wl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                        yp9 yp9Var = kr9Var.S3;
                        if (yp9Var != null) {
                            yp9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        kr9Var.h3.O(true);
                        yp9 yp9Var2 = kr9Var.S3;
                        if (yp9Var2 != null) {
                            yp9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bs9 bs9Var = (bs9) obj;
                wl0 wl0Var2 = bs9Var.a;
                if (wl0Var2 != null && (zr9Var = bs9Var.H) != null) {
                    ((gr9) zr9Var).a.q3.x(wl0Var2);
                    return;
                }
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    g2a g2aVar = saveToGallerySettingsActivity.c;
                    l.put(g2aVar.d, g2aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 15:
                ((k3a) obj).onBackPressed();
                return;
            case 16:
                ((x34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 17:
                ((hk5) obj).dismiss();
                return;
            case 18:
                y4a y4aVar = (y4a) ((wy0) obj).d;
                Activity activity = y4aVar.G;
                e eVar2 = y4aVar.H;
                int i2 = c81.i1;
                if (eVar2 != null && activity != null) {
                    final c81 c81Var = new c81((byte) 1, activity, false);
                    c81Var.u0 = false;
                    c81Var.t0 = false;
                    int i3 = eyb.X5;
                    c81Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(eyb.c0(eyb.u0(eyb.c6, c81Var.H0), 1, -1));
                    gzb.s(imageView, eyb.sj, c81Var.H0, PorterDuff.Mode.SRC_ATOP);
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
                                    lt3 q = lt3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ht3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = bm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, j3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    ycb ycbVar = new ycb(activity, c81Var.a);
                    ycbVar.setStickerNum(9);
                    ycbVar.getImageReceiver().M(1);
                    linearLayout.addView(ycbVar, j3f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = eyb.d5;
                    gzb.X(textView, i4, null);
                    zu2.p(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, j3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    gzb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ii6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, j3f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(ii6.M0(2131748415, null));
                    gzb.X(textView3, eyb.Bi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = eyb.xi;
                    int v0 = eyb.v0(null, i5, false);
                    int o = hp2.o(eyb.v0(null, i3, false), 120);
                    xv9 g0 = eyb.g0(M2, M2, M2, M2, v0, o, o);
                    czb M3 = gzb.M(i5);
                    czb g = gzb.g(i3, 120);
                    textView3.setBackground(g0);
                    gzb.j(textView3, g0, M3, g, null);
                    linearLayout.addView(textView3, j3f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(ii6.M0(2131752052, null));
                    gzb.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int o2 = hp2.o(eyb.v0(null, i5, false), 120);
                    xv9 g02 = eyb.g0(M4, M4, M4, M4, 0, o2, o2);
                    czb g2 = gzb.g(i5, 120);
                    textView4.setBackground(g02);
                    gzb.j(textView4, g02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, j3f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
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
                                    lt3 q = lt3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ht3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    c81Var.show();
                    return;
                }
                return;
            case 19:
                gu0 gu0Var = ((a5a) obj).d;
                gu0Var.setText("");
                bm.H3(gu0Var);
                return;
            case 20:
                new st8(((m5a) obj).b, 24, true).show();
                return;
            case 21:
                ((k6a) obj).R(false);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                bb7 bb7Var = secretMediaViewer.g0;
                if (bb7Var != null) {
                    TLRPC.Message message = bb7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        vm5 vm5Var = secretMediaViewer.r;
                        if (vm5Var.W) {
                            vm5Var.f(true);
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
                bba bbaVar = (bba) obj;
                if (bbaVar.R1 instanceof TLRPC.User) {
                    o61 o61Var2 = bbaVar.Y1;
                    if (!o61Var2.R) {
                        o61Var2.setLoading(true);
                        bbaVar.T0((TLRPC.User) bbaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                Runnable runnable = ((vba) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 26:
                gda gdaVar = (gda) obj;
                jk jkVar = gdaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                gdaVar.z0(ik.j(0L, jkVar2), true, false, true);
                gdaVar.i1.setText("");
                return;
            case 27:
                SessionsActivity sessionsActivity = ((fka) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        zb1.k0(sessionsActivity.getParentActivity(), 2, new dka(sessionsActivity));
                        return;
                    }
                }
                return;
            case 28:
                coa coaVar = (coa) ((bz3) obj).w;
                ArrayList arrayList = coaVar.s;
                if (!arrayList.isEmpty()) {
                    coaVar.r = TextUtils.join(" ", arrayList).toString();
                    coaVar.n = false;
                    coaVar.d();
                    coaVar.x = null;
                    if (coaVar.b != 0) {
                        coaVar.b = (byte) 0;
                        boa boaVar = coaVar.I;
                        if (boaVar != null) {
                            ((tj3) boaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar3 = ((cra) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).o();
                    return;
                }
                return;
        }
    }
}
