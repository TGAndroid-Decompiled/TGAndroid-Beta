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
public final class b19 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public b19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        yvc yvcVar;
        mm0 mm0Var;
        zy9 zy9Var;
        byte b = this.a;
        p5e p5eVar = null;
        p5eVar = null;
        p5eVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                k19 k19Var = (k19) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                k19 k19Var2 = premiumPreviewFragment.f;
                if (k19Var2 != null && (tL_premiumSubscriptionOption = k19Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = yj0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        p5eVar = obj2;
                    } else {
                        nn6.k("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.v0(premiumPreviewFragment, k19Var, "settings", p5eVar);
                return;
            case 1:
                final n19 n19Var = (n19) obj;
                p8 p8Var = n19Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = n19Var.L2;
                    yvc yvcVar2 = new yvc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            n19 n19Var2 = n19Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    n19Var2.K2.b(false);
                                    n19Var2.dismiss();
                                    cm.g3(new l19(n19Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    n19Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) n19Var2.b, n19Var2.K0, new l19(n19Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    yvc yvcVar3 = new yvc() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            n19 n19Var2 = n19Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    n19Var2.K2.b(false);
                                    n19Var2.dismiss();
                                    cm.g3(new l19(n19Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    n19Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) n19Var2.b, n19Var2.K0, new l19(n19Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                    TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                    tL_payments_applyGiftCode.slug = str2;
                    connectionsManager.sendRequest(tL_payments_applyGiftCode, new gp0(yvcVar3, yvcVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 2:
                ((q19) obj).dismiss();
                return;
            case 3:
                a29 a29Var = ((z19) obj).y;
                if (a29Var.r && (yvcVar = a29Var.f) != null) {
                    yvcVar.a(5);
                    return;
                }
                return;
            case 4:
                PrivacyControlActivity privacyControlActivity = ((d39) obj).d;
                privacyControlActivity.showDialog(new m09((e) privacyControlActivity, 27, false));
                return;
            case 5:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                gk2 gk2Var = (gk2) view;
                int intValue = ((Integer) gk2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                gk2Var.c(z, true);
                return;
            case 6:
                q39 q39Var = (q39) obj;
                if (!q39Var.a) {
                    if (q39Var.y == 0 && q39Var.H) {
                        ((Activity) q39Var.getContext()).startActivityForResult(((MediaProjectionManager) q39Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        q39Var.a(false, true);
                        return;
                    }
                }
                return;
            case 7:
                c5d c5dVar = (c5d) obj;
                if (!c5dVar.a) {
                    if (c5dVar.x == 0) {
                        ((Activity) c5dVar.getContext()).startActivityForResult(((MediaProjectionManager) c5dVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        c5dVar.a(false, true);
                        return;
                    }
                }
                return;
            case 8:
                ((sb9) obj).dismiss();
                return;
            case 9:
                hd9 hd9Var = (hd9) obj;
                ProxyListActivity proxyListActivity = hd9Var.s;
                gwa gwaVar = hd9Var.d;
                ?? eVar = new e(null);
                eVar.e = new aua[3];
                eVar.f = new r3c[2];
                eVar.s = new ii9[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new kd9(eVar, (byte) 0);
                eVar.N = gwaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 10:
                ((ze9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 11:
                nr9 nr9Var = (nr9) obj;
                f71 f71Var = nr9Var.s;
                if (f71Var.h0 && !f71Var.U) {
                    f71Var.setLoading(true);
                    or9 or9Var = nr9Var.w;
                    CharSequence text = ((TextView) nr9Var.h.b).getText();
                    byte[] bArr = nr9Var.d.option;
                    String charSequence = nr9Var.n.getText().toString();
                    int i = or9.u1;
                    or9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 12:
                lr9 lr9Var = (lr9) ((iq0) obj).e;
                if (lr9Var != null) {
                    lr9Var.run();
                    return;
                }
                return;
            case 13:
                lv9 lv9Var = (lv9) obj;
                sx9 sx9Var = lv9Var.h;
                if (sx9Var != null && (mm0Var = lv9Var.f) != null) {
                    ky9 ky9Var = sx9Var.a;
                    if (ky9.A3(mm0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mm0Var.b;
                        xw9 xw9Var = ky9Var.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        ky9Var.k3.O(true);
                        xw9 xw9Var2 = ky9Var.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                bz9 bz9Var = (bz9) obj;
                mm0 mm0Var2 = bz9Var.a;
                if (mm0Var2 != null && (zy9Var = bz9Var.K) != null) {
                    ((gy9) zy9Var).a.t3.D(mm0Var2);
                    return;
                }
                return;
            case 15:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    w9a w9aVar = saveToGallerySettingsActivity.c;
                    l.put(w9aVar.d, w9aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 16:
                ((cba) obj).onBackPressed();
                return;
            case 17:
                ((r64) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 18:
                ((bp5) obj).dismiss();
                return;
            case 19:
                rca rcaVar = (rca) ((kz0) obj).d;
                Activity activity = rcaVar.J;
                e eVar2 = rcaVar.K;
                int i2 = t81.l1;
                if (eVar2 != null && activity != null) {
                    final t81 t81Var = new t81((byte) 1, activity, false);
                    t81Var.x0 = false;
                    t81Var.w0 = false;
                    int i3 = j6c.X5;
                    t81Var.G(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(j6c.c0(j6c.u0(j6c.c6, t81Var.K0), 1, -1));
                    m7c.s(imageView, j6c.sj, t81Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231317);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            t81 t81Var2 = t81Var;
                            switch (b2) {
                                case 0:
                                    t81Var2.dismiss();
                                    return;
                                default:
                                    t81Var2.dismiss();
                                    bw3 q = bw3.q(t81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new xv3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = cm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, zdf.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    skb skbVar = new skb(activity, t81Var.a);
                    skbVar.setStickerNum(9);
                    skbVar.getImageReceiver().L(1);
                    linearLayout.addView(skbVar, zdf.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = j6c.d5;
                    m7c.X(textView, i4, null);
                    xv2.q(20.0f, 1, 2131751305, textView, null);
                    linearLayout.addView(textView, zdf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    m7c.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(on6.a0("DownloadedFilesMessage", null, 2131751304, new Object[0]));
                    linearLayout.addView(textView2, zdf.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(cm.o());
                    textView3.setText(on6.M0(2131748379, null));
                    m7c.X(textView3, j6c.Bi, null);
                    int M2 = cm.M(8.0f);
                    int i5 = j6c.xi;
                    int v0 = j6c.v0(null, i5, false);
                    int o = lq2.o(j6c.v0(null, i3, false), 120);
                    w2a g0 = j6c.g0(M2, M2, M2, M2, v0, o, o);
                    i7c M3 = m7c.M(i5);
                    i7c g = m7c.g(i3, 120);
                    textView3.setBackground(g0);
                    m7c.j(textView3, g0, M3, g, null);
                    linearLayout.addView(textView3, zdf.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(cm.o());
                    textView4.setText(on6.M0(2131752052, null));
                    m7c.X(textView4, i5, null);
                    int M4 = cm.M(8.0f);
                    int o2 = lq2.o(j6c.v0(null, i5, false), 120);
                    w2a g02 = j6c.g0(M4, M4, M4, M4, 0, o2, o2);
                    i7c g2 = m7c.g(i5, 120);
                    textView4.setBackground(g02);
                    m7c.j(textView4, g02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, zdf.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    t81Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new tj3(t81Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            t81 t81Var2 = t81Var;
                            switch (b2) {
                                case 0:
                                    t81Var2.dismiss();
                                    return;
                                default:
                                    t81Var2.dismiss();
                                    bw3 q = bw3.q(t81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new xv3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    t81Var.show();
                    return;
                }
                return;
            case 20:
                uu0 uu0Var = ((tca) obj).d;
                uu0Var.setText("");
                cm.H3(uu0Var);
                return;
            case 21:
                new m09(((fda) obj).b, 24, true).show();
                return;
            case 22:
                ((dea) obj).R(false);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                ug7 ug7Var = secretMediaViewer.j0;
                if (ug7Var != null) {
                    TLRPC.Message message = ug7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        pr5 pr5Var = secretMediaViewer.r;
                        if (pr5Var.c0) {
                            pr5Var.f(true);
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
                ((nw0) obj).finishFragment();
                return;
            case 25:
                wia wiaVar = (wia) obj;
                if (wiaVar.U1 instanceof TLRPC.User) {
                    f71 f71Var2 = wiaVar.b2;
                    if (!f71Var2.U) {
                        f71Var2.setLoading(true);
                        wiaVar.T0((TLRPC.User) wiaVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                Runnable runnable = ((qja) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                dla dlaVar = (dla) obj;
                kk kkVar = dlaVar.x1.a;
                kk kkVar2 = kk.b;
                if (kkVar == kkVar2) {
                    kkVar2 = kk.a;
                }
                dlaVar.y0(jk.j(0L, kkVar2), true, false, true);
                dlaVar.l1.setText("");
                return;
            case 28:
                SessionsActivity sessionsActivity = ((dsa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        qc1.q0(sessionsActivity.getParentActivity(), 2, new bsa(sessionsActivity));
                        return;
                    }
                }
                return;
            default:
                cwa cwaVar = (cwa) ((v14) obj).w;
                ArrayList arrayList = cwaVar.s;
                if (!arrayList.isEmpty()) {
                    cwaVar.r = TextUtils.join(" ", arrayList).toString();
                    cwaVar.n = false;
                    cwaVar.d();
                    cwaVar.x = null;
                    if (cwaVar.b != 0) {
                        cwaVar.b = (byte) 0;
                        bwa bwaVar = cwaVar.L;
                        if (bwaVar != null) {
                            ((hm3) bwaVar).g(0);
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
