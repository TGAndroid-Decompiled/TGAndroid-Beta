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
public final class pu8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public pu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xmc xmcVar;
        wl0 wl0Var;
        yr9 yr9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                final su8 su8Var = (su8) obj;
                p8 p8Var = su8Var.H2;
                if (!p8Var.a.R) {
                    p8Var.b(true);
                    String str = su8Var.I2;
                    xmc xmcVar2 = new xmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            su8 su8Var2 = su8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    su8Var2.H2.b(false);
                                    su8Var2.dismiss();
                                    bm.g3(new qu8(su8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    su8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) su8Var2.b, su8Var2.H0, new qu8(su8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    xmc xmcVar3 = new xmc() {
                        @Override
                        public final void a(Object obj2) {
                            byte b2 = r2;
                            su8 su8Var2 = su8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj2;
                                    su8Var2.H2.b(false);
                                    su8Var2.dismiss();
                                    bm.g3(new qu8(su8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    su8Var2.H2.b(false);
                                    ho0.c((TLRPC.TL_error) obj2, (FrameLayout) su8Var2.b, su8Var2.H0, new qu8(su8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dlc.t0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(xmcVar3, xmcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 1:
                ((vu8) obj).dismiss();
                return;
            case 2:
                ev8 ev8Var = ((dv8) obj).y;
                if (ev8Var.r && (xmcVar = ev8Var.f) != null) {
                    xmcVar.a(5);
                    return;
                }
                return;
            case 3:
                PrivacyControlActivity privacyControlActivity = ((iw8) obj).d;
                privacyControlActivity.showDialog(new rt8((e) privacyControlActivity, 27, false));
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
                uw8 uw8Var = (uw8) obj;
                if (!uw8Var.a) {
                    if (uw8Var.y == 0 && uw8Var.E) {
                        ((Activity) uw8Var.getContext()).startActivityForResult(((MediaProjectionManager) uw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        uw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                quc qucVar = (quc) obj;
                if (!qucVar.a) {
                    if (qucVar.x == 0) {
                        ((Activity) qucVar.getContext()).startActivityForResult(((MediaProjectionManager) qucVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        qucVar.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                ((x49) obj).dismiss();
                return;
            case 8:
                m69 m69Var = (m69) obj;
                ProxyListActivity proxyListActivity = m69Var.s;
                foa foaVar = m69Var.d;
                ?? eVar = new e(null);
                eVar.e = new zla[3];
                eVar.f = new mvb[2];
                eVar.s = new kb9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new p69(eVar, (byte) 0);
                eVar.K = foaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 9:
                ((c89) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 10:
                nk9 nk9Var = (nk9) obj;
                o61 o61Var = nk9Var.s;
                if (o61Var.e0 && !o61Var.R) {
                    o61Var.setLoading(true);
                    ok9 ok9Var = nk9Var.w;
                    CharSequence text = ((TextView) nk9Var.h.b).getText();
                    byte[] bArr = nk9Var.d.option;
                    String charSequence = nk9Var.n.getText().toString();
                    int i = ok9.r1;
                    ok9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 11:
                lk9 lk9Var = (lk9) ((sp0) obj).e;
                if (lk9Var != null) {
                    lk9Var.run();
                    return;
                }
                return;
            case 12:
                lo9 lo9Var = (lo9) obj;
                sq9 sq9Var = lo9Var.h;
                if (sq9Var != null && (wl0Var = lo9Var.f) != null) {
                    jr9 jr9Var = sq9Var.a;
                    if (jr9.A3(wl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                        xp9 xp9Var = jr9Var.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        jr9Var.h3.O(true);
                        xp9 xp9Var2 = jr9Var.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                as9 as9Var = (as9) obj;
                wl0 wl0Var2 = as9Var.a;
                if (wl0Var2 != null && (yr9Var = as9Var.H) != null) {
                    ((fr9) yr9Var).a.q3.x(wl0Var2);
                    return;
                }
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    f2a f2aVar = saveToGallerySettingsActivity.c;
                    l.put(f2aVar.d, f2aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 15:
                ((j3a) obj).onBackPressed();
                return;
            case 16:
                ((w34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 17:
                ((gk5) obj).dismiss();
                return;
            case 18:
                x4a x4aVar = (x4a) ((wy0) obj).d;
                Activity activity = x4aVar.G;
                e eVar2 = x4aVar.H;
                int i2 = c81.i1;
                if (eVar2 != null && activity != null) {
                    final c81 c81Var = new c81((byte) 1, activity, false);
                    c81Var.u0 = false;
                    c81Var.t0 = false;
                    int i3 = cyb.X5;
                    c81Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(cyb.c0(cyb.u0(cyb.c6, c81Var.H0), 1, -1));
                    ezb.s(imageView, cyb.sj, c81Var.H0, PorterDuff.Mode.SRC_ATOP);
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
                                    kt3 q = kt3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new gt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = bm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, h3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    xcb xcbVar = new xcb(activity, c81Var.a);
                    xcbVar.setStickerNum(9);
                    xcbVar.getImageReceiver().M(1);
                    linearLayout.addView(xcbVar, h3f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = cyb.d5;
                    ezb.X(textView, i4, null);
                    zu2.p(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, h3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    ezb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(hi6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, h3f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(hi6.M0(2131748415, null));
                    ezb.X(textView3, cyb.Bi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = cyb.xi;
                    int v0 = cyb.v0(null, i5, false);
                    int o = hp2.o(cyb.v0(null, i3, false), 120);
                    wv9 g0 = cyb.g0(M2, M2, M2, M2, v0, o, o);
                    azb M3 = ezb.M(i5);
                    azb g = ezb.g(i3, 120);
                    textView3.setBackground(g0);
                    ezb.j(textView3, g0, M3, g, null);
                    linearLayout.addView(textView3, h3f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(hi6.M0(2131752052, null));
                    ezb.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int o2 = hp2.o(cyb.v0(null, i5, false), 120);
                    wv9 g02 = cyb.g0(M4, M4, M4, M4, 0, o2, o2);
                    azb g2 = ezb.g(i5, 120);
                    textView4.setBackground(g02);
                    ezb.j(textView4, g02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, h3f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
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
                                    kt3 q = kt3.q(c81Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new gt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    c81Var.show();
                    return;
                }
                return;
            case 19:
                gu0 gu0Var = ((z4a) obj).d;
                gu0Var.setText("");
                bm.H3(gu0Var);
                return;
            case 20:
                new rt8(((l5a) obj).b, 24, true).show();
                return;
            case 21:
                ((j6a) obj).R(false);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                ab7 ab7Var = secretMediaViewer.g0;
                if (ab7Var != null) {
                    TLRPC.Message message = ab7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        um5 um5Var = secretMediaViewer.r;
                        if (um5Var.W) {
                            um5Var.f(true);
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
                aba abaVar = (aba) obj;
                if (abaVar.R1 instanceof TLRPC.User) {
                    o61 o61Var2 = abaVar.Y1;
                    if (!o61Var2.R) {
                        o61Var2.setLoading(true);
                        abaVar.T0((TLRPC.User) abaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                Runnable runnable = ((uba) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 26:
                fda fdaVar = (fda) obj;
                jk jkVar = fdaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                fdaVar.z0(ik.j(0L, jkVar2), true, false, true);
                fdaVar.i1.setText("");
                return;
            case 27:
                SessionsActivity sessionsActivity = ((eka) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        zb1.k0(sessionsActivity.getParentActivity(), 2, new cka(sessionsActivity));
                        return;
                    }
                }
                return;
            case 28:
                boa boaVar = (boa) ((az3) obj).w;
                ArrayList arrayList = boaVar.s;
                if (!arrayList.isEmpty()) {
                    boaVar.r = TextUtils.join(" ", arrayList).toString();
                    boaVar.n = false;
                    boaVar.d();
                    boaVar.x = null;
                    if (boaVar.b != 0) {
                        boaVar.b = (byte) 0;
                        aoa aoaVar = boaVar.I;
                        if (aoaVar != null) {
                            ((tj3) aoaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                e eVar3 = ((bra) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).o();
                    return;
                }
                return;
        }
    }
}
