package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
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
public final class au8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public au8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        kl0 kl0Var;
        sp9 sp9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = ((eu8) obj).d;
                privacyControlActivity.showDialog(new mr8((e) privacyControlActivity, 27, false));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ii2 ii2Var = (ii2) view;
                int intValue = ((Integer) ii2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                ii2Var.c(z, true);
                return;
            case 2:
                qu8 qu8Var = (qu8) obj;
                if (!qu8Var.a) {
                    if (qu8Var.y == 0 && qu8Var.E) {
                        ((Activity) qu8Var.getContext()).startActivityForResult(((MediaProjectionManager) qu8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        qu8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                yrc yrcVar = (yrc) obj;
                if (!yrcVar.a) {
                    if (yrcVar.x == 0) {
                        ((Activity) yrcVar.getContext()).startActivityForResult(((MediaProjectionManager) yrcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        yrcVar.a(false, true);
                        return;
                    }
                }
                return;
            case 4:
                ((j29) obj).dismiss();
                return;
            case 5:
                z39 z39Var = (z39) obj;
                ProxyListActivity proxyListActivity = z39Var.s;
                sla slaVar = z39Var.d;
                ?? eVar = new e(null);
                eVar.e = new mja[3];
                eVar.f = new tsb[2];
                eVar.s = new b99[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new c49(eVar, (byte) 0);
                eVar.K = slaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 6:
                ((s59) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 7:
                ci9 ci9Var = (ci9) obj;
                b61 b61Var = ci9Var.s;
                if (b61Var.e0 && !b61Var.R) {
                    b61Var.setLoading(true);
                    di9 di9Var = ci9Var.w;
                    CharSequence text = ((TextView) ci9Var.h.b).getText();
                    byte[] bArr = ci9Var.d.option;
                    String charSequence = ci9Var.n.getText().toString();
                    int i = di9.r1;
                    di9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 8:
                ai9 ai9Var = (ai9) ((hp0) obj).e;
                if (ai9Var != null) {
                    ai9Var.run();
                    return;
                }
                return;
            case 9:
                ((nj9) obj).performClick();
                return;
            case 10:
                hm9 hm9Var = (hm9) obj;
                mo9 mo9Var = hm9Var.h;
                if (mo9Var != null && (kl0Var = hm9Var.f) != null) {
                    dp9 dp9Var = mo9Var.a;
                    if (dp9.z3(kl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) kl0Var.b;
                        rn9 rn9Var = dp9Var.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        dp9Var.g3.O(true);
                        rn9 rn9Var2 = dp9Var.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
                up9 up9Var = (up9) obj;
                kl0 kl0Var2 = up9Var.a;
                if (kl0Var2 != null && (sp9Var = up9Var.H) != null) {
                    ((zo9) sp9Var).a.p3.m(kl0Var2);
                    return;
                }
                return;
            case 12:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    zz9 zz9Var = saveToGallerySettingsActivity.c;
                    l.put(zz9Var.d, zz9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 13:
                ((d1a) obj).onBackPressed();
                return;
            case 14:
                ((a34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 15:
                ((ai5) obj).dismiss();
                return;
            case 16:
                r2a r2aVar = (r2a) ((my0) obj).d;
                Activity activity = r2aVar.G;
                e eVar2 = r2aVar.H;
                int i2 = p71.i1;
                if (eVar2 != null && activity != null) {
                    final p71 p71Var = new p71((byte) 1, activity, false);
                    p71Var.u0 = false;
                    p71Var.t0 = false;
                    int i3 = lvb.d6;
                    p71Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(lvb.f0(lvb.v0(lvb.i6, p71Var.H0), 1, -1));
                    jwb.s(imageView, lvb.Aj, p71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            p71 p71Var2 = p71Var;
                            switch (b2) {
                                case 0:
                                    p71Var2.dismiss();
                                    return;
                                default:
                                    p71Var2.dismiss();
                                    os3 q = os3.q(p71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ks3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = pl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, j0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    hab habVar = new hab(activity, p71Var.a);
                    habVar.setStickerNum(9);
                    habVar.getImageReceiver().M(1);
                    linearLayout.addView(habVar, j0f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = lvb.j5;
                    jwb.X(textView, i4, null);
                    zt2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, j0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    jwb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ag6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, j0f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(pl.o());
                    textView3.setText(ag6.M0(2131748440, null));
                    jwb.X(textView3, lvb.Ji, null);
                    int M2 = pl.M(8.0f);
                    int i5 = lvb.Fi;
                    int w0 = lvb.w0(null, i5, false);
                    int o = mo2.o(lvb.w0(null, i3, false), 120);
                    fg0 i0 = lvb.i0(M2, M2, M2, M2, w0, o, o);
                    fwb M3 = jwb.M(i5);
                    fwb g = jwb.g(i3, 120);
                    textView3.setBackground(i0);
                    jwb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, j0f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(pl.o());
                    textView4.setText(ag6.M0(2131752050, null));
                    jwb.X(textView4, i5, null);
                    int M4 = pl.M(8.0f);
                    int o2 = mo2.o(lvb.w0(null, i5, false), 120);
                    fg0 i02 = lvb.i0(M4, M4, M4, M4, 0, o2, o2);
                    fwb g2 = jwb.g(i5, 120);
                    textView4.setBackground(i02);
                    jwb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, j0f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    p71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new ig3(p71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            p71 p71Var2 = p71Var;
                            switch (b2) {
                                case 0:
                                    p71Var2.dismiss();
                                    return;
                                default:
                                    p71Var2.dismiss();
                                    os3 q = os3.q(p71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ks3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    p71Var.show();
                    return;
                }
                return;
            case 17:
                wt0 wt0Var = ((t2a) obj).d;
                wt0Var.setText("");
                pl.G3(wt0Var);
                return;
            case 18:
                new mr8(((g3a) obj).b, 24, true).show();
                return;
            case 19:
                ((g4a) obj).Q(false);
                return;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                e97 e97Var = secretMediaViewer.g0;
                if (e97Var != null) {
                    TLRPC.Message message = e97Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ok5 ok5Var = secretMediaViewer.r;
                        if (ok5Var.W) {
                            ok5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 21:
                u8a u8aVar = (u8a) obj;
                if (u8aVar.R1 instanceof TLRPC.User) {
                    b61 b61Var2 = u8aVar.Y1;
                    if (!b61Var2.R) {
                        b61Var2.setLoading(true);
                        u8aVar.T0((TLRPC.User) u8aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                Runnable runnable = ((o9a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                aba abaVar = (aba) obj;
                xj xjVar = abaVar.u1.a;
                xj xjVar2 = xj.b;
                if (xjVar == xjVar2) {
                    xjVar2 = xj.a;
                }
                abaVar.z0(wj.j(0L, xjVar2), true, false, true);
                abaVar.i1.setText("");
                return;
            case 24:
                SessionsActivity sessionsActivity = ((sha) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        mb1.j0(sessionsActivity.getParentActivity(), 2, new qha(sessionsActivity));
                        return;
                    }
                }
                return;
            case 25:
                nla nlaVar = (nla) ((ey3) obj).w;
                ArrayList arrayList = nlaVar.s;
                if (!arrayList.isEmpty()) {
                    nlaVar.r = TextUtils.join(" ", arrayList).toString();
                    nlaVar.n = false;
                    nlaVar.d();
                    nlaVar.x = null;
                    if (nlaVar.b != 0) {
                        nlaVar.b = (byte) 0;
                        mla mlaVar = nlaVar.I;
                        if (mlaVar != null) {
                            ((wi3) mlaVar).h(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 26:
                e eVar3 = ((ooa) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 27:
                ((yma) obj).run();
                return;
            case 28:
                gqa gqaVar = (gqa) obj;
                if (gqaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    dqa dqaVar = gqaVar.d;
                    int i6 = gqaVar.c[intValue2];
                    e97 e97Var2 = gqaVar.b[intValue2];
                    ek4 ek4Var = ((ck4) ((ap3) dqaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
                    ek4Var.e(i6, gqaVar, e97Var2, intValue2);
                    return;
                }
                return;
            default:
                qsa qsaVar = (qsa) obj;
                if (!qsaVar.y.f && qsaVar.E.f) {
                    if (qsaVar.x.f) {
                        nsa nsaVar = qsaVar.a;
                        int i7 = qsaVar.b;
                        d6 d6Var = nsaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i7);
                            return;
                        }
                        return;
                    } else if (qsaVar.c == psa.b) {
                        pl.C3(4.0f, qsaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
