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
public final class su8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public su8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        cnc cncVar;
        wl0 wl0Var;
        bs9 bs9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                final vu8 vu8Var = (vu8) obj;
                p8 p8Var = vu8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str = vu8Var.I2;
                    cnc cncVar2 = new cnc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            vu8 vu8Var2 = vu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    vu8Var2.H2.b(false);
                                    vu8Var2.dismiss();
                                    bm.g3(new tu8(vu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    vu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) vu8Var2.b, vu8Var2.H0, new tu8(vu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    cnc cncVar3 = new cnc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            vu8 vu8Var2 = vu8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    vu8Var2.H2.b(false);
                                    vu8Var2.dismiss();
                                    bm.g3(new tu8(vu8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    vu8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) vu8Var2.b, vu8Var2.H0, new tu8(vu8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ilc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(cncVar3, cncVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 1:
                ((yu8) obj).dismiss();
                return;
            case 2:
                hv8 hv8Var = ((gv8) obj).y;
                if (hv8Var.r && (cncVar = hv8Var.f) != null) {
                    cncVar.a(5);
                    return;
                }
                return;
            case 3:
                PrivacyControlActivity privacyControlActivity = ((lw8) obj).d;
                privacyControlActivity.showDialog(new ut8((e) privacyControlActivity, 27, false));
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
                xw8 xw8Var = (xw8) obj;
                if (!xw8Var.a) {
                    if (xw8Var.y == 0 && xw8Var.E) {
                        ((Activity) xw8Var.getContext()).startActivityForResult(((MediaProjectionManager) xw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        xw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                uuc uucVar = (uuc) obj;
                if (!uucVar.a) {
                    if (uucVar.x == 0) {
                        ((Activity) uucVar.getContext()).startActivityForResult(((MediaProjectionManager) uucVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        uucVar.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                ((a59) obj).dismiss();
                return;
            case 8:
                p69 p69Var = (p69) obj;
                ProxyListActivity proxyListActivity = p69Var.s;
                ioa ioaVar = p69Var.d;
                ?? eVar = new e(null);
                eVar.e = new cma[3];
                eVar.f = new qvb[2];
                eVar.s = new nb9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new s69(eVar, (byte) 0);
                eVar.K = ioaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 9:
                ((f89) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 10:
                qk9 qk9Var = (qk9) obj;
                o61 o61Var = qk9Var.s;
                if (o61Var.e0 && !o61Var.R) {
                    o61Var.setLoading(true);
                    rk9 rk9Var = qk9Var.w;
                    CharSequence text = ((TextView) qk9Var.h.b).getText();
                    byte[] bArr = qk9Var.d.option;
                    String charSequence = qk9Var.n.getText().toString();
                    int i = rk9.r1;
                    rk9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 11:
                ok9 ok9Var = (ok9) ((sp0) obj).e;
                if (ok9Var != null) {
                    ok9Var.run();
                    return;
                }
                return;
            case 12:
                oo9 oo9Var = (oo9) obj;
                vq9 vq9Var = oo9Var.h;
                if (vq9Var != null && (wl0Var = oo9Var.f) != null) {
                    mr9 mr9Var = vq9Var.a;
                    if (mr9.A3(wl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                        aq9 aq9Var = mr9Var.S3;
                        if (aq9Var != null) {
                            aq9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        mr9Var.h3.O(true);
                        aq9 aq9Var2 = mr9Var.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ds9 ds9Var = (ds9) obj;
                wl0 wl0Var2 = ds9Var.a;
                if (wl0Var2 != null && (bs9Var = ds9Var.H) != null) {
                    ((ir9) bs9Var).a.q3.x(wl0Var2);
                    return;
                }
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    i2a i2aVar = saveToGallerySettingsActivity.c;
                    l.put(i2aVar.d, i2aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 15:
                ((m3a) obj).onBackPressed();
                return;
            case 16:
                ((x34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 17:
                ((jk5) obj).dismiss();
                return;
            case 18:
                a5a a5aVar = (a5a) ((wy0) obj).d;
                Activity activity = a5aVar.G;
                e eVar2 = a5aVar.H;
                int i2 = c81.i1;
                if (eVar2 != null && activity != null) {
                    final c81 c81Var = new c81((byte) 1, activity, false);
                    c81Var.u0 = false;
                    c81Var.t0 = false;
                    int i3 = gyb.X5;
                    c81Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(gyb.c0(gyb.u0(gyb.c6, c81Var.H0), 1, -1));
                    izb.s(imageView, gyb.sj, c81Var.H0, PorterDuff.Mode.SRC_ATOP);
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
                    frameLayout.addView(imageView, l3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    adb adbVar = new adb(activity, c81Var.a);
                    adbVar.setStickerNum(9);
                    adbVar.getImageReceiver().M(1);
                    linearLayout.addView(adbVar, l3f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = gyb.d5;
                    izb.X(textView, i4, null);
                    zu2.p(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, l3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    izb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ki6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, l3f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(ki6.M0(2131748415, null));
                    izb.X(textView3, gyb.Bi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = gyb.xi;
                    int v0 = gyb.v0(null, i5, false);
                    int o = hp2.o(gyb.v0(null, i3, false), 120);
                    zv9 g0 = gyb.g0(M2, M2, M2, M2, v0, o, o);
                    ezb M3 = izb.M(i5);
                    ezb g = izb.g(i3, 120);
                    textView3.setBackground(g0);
                    izb.j(textView3, g0, M3, g, null);
                    linearLayout.addView(textView3, l3f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(ki6.M0(2131752052, null));
                    izb.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int o2 = hp2.o(gyb.v0(null, i5, false), 120);
                    zv9 g02 = gyb.g0(M4, M4, M4, M4, 0, o2, o2);
                    ezb g2 = izb.g(i5, 120);
                    textView4.setBackground(g02);
                    izb.j(textView4, g02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, l3f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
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
                gu0 gu0Var = ((c5a) obj).d;
                gu0Var.setText("");
                bm.H3(gu0Var);
                return;
            case 20:
                new ut8(((o5a) obj).b, 24, true).show();
                return;
            case 21:
                ((m6a) obj).R(false);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                db7 db7Var = secretMediaViewer.g0;
                if (db7Var != null) {
                    TLRPC.Message message = db7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        xm5 xm5Var = secretMediaViewer.r;
                        if (xm5Var.W) {
                            xm5Var.f(true);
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
                dba dbaVar = (dba) obj;
                if (dbaVar.R1 instanceof TLRPC.User) {
                    o61 o61Var2 = dbaVar.Y1;
                    if (!o61Var2.R) {
                        o61Var2.setLoading(true);
                        dbaVar.T0((TLRPC.User) dbaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                Runnable runnable = ((xba) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 26:
                ida idaVar = (ida) obj;
                jk jkVar = idaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                idaVar.z0(ik.j(0L, jkVar2), true, false, true);
                idaVar.i1.setText("");
                return;
            case 27:
                SessionsActivity sessionsActivity = ((hka) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        zb1.k0(sessionsActivity.getParentActivity(), 2, new fka(sessionsActivity));
                        return;
                    }
                }
                return;
            case 28:
                eoa eoaVar = (eoa) ((bz3) obj).w;
                ArrayList arrayList = eoaVar.s;
                if (!arrayList.isEmpty()) {
                    eoaVar.r = TextUtils.join(" ", arrayList).toString();
                    eoaVar.n = false;
                    eoaVar.d();
                    eoaVar.x = null;
                    if (eoaVar.b != 0) {
                        eoaVar.b = (byte) 0;
                        doa doaVar = eoaVar.I;
                        if (doaVar != null) {
                            ((tj3) doaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar3 = ((era) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).o();
                    return;
                }
                return;
        }
    }
}
