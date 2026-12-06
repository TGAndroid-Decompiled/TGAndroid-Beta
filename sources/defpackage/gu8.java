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
public final class gu8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public gu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        ql0 ql0Var;
        dq9 dq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = ((ku8) obj).d;
                privacyControlActivity.showDialog(new tr8((e) privacyControlActivity, 27, false));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ni2 ni2Var = (ni2) view;
                int intValue = ((Integer) ni2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                ni2Var.c(z, true);
                return;
            case 2:
                wu8 wu8Var = (wu8) obj;
                if (!wu8Var.a) {
                    if (wu8Var.y == 0 && wu8Var.E) {
                        ((Activity) wu8Var.getContext()).startActivityForResult(((MediaProjectionManager) wu8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        wu8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                gsc gscVar = (gsc) obj;
                if (!gscVar.a) {
                    if (gscVar.x == 0) {
                        ((Activity) gscVar.getContext()).startActivityForResult(((MediaProjectionManager) gscVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        gscVar.a(false, true);
                        return;
                    }
                }
                return;
            case 4:
                ((s29) obj).dismiss();
                return;
            case 5:
                i49 i49Var = (i49) obj;
                ProxyListActivity proxyListActivity = i49Var.s;
                ema emaVar = i49Var.d;
                ?? eVar = new e(null);
                eVar.e = new xja[3];
                eVar.f = new atb[2];
                eVar.s = new k99[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new l49(eVar, (byte) 0);
                eVar.K = emaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 6:
                ((b69) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 7:
                ni9 ni9Var = (ni9) obj;
                g61 g61Var = ni9Var.s;
                if (g61Var.e0 && !g61Var.R) {
                    g61Var.setLoading(true);
                    oi9 oi9Var = ni9Var.w;
                    CharSequence text = ((TextView) ni9Var.h.b).getText();
                    byte[] bArr = ni9Var.d.option;
                    String charSequence = ni9Var.n.getText().toString();
                    int i = oi9.r1;
                    oi9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 8:
                li9 li9Var = (li9) ((mp0) obj).e;
                if (li9Var != null) {
                    li9Var.run();
                    return;
                }
                return;
            case 9:
                ((yj9) obj).performClick();
                return;
            case 10:
                sm9 sm9Var = (sm9) obj;
                xo9 xo9Var = sm9Var.h;
                if (xo9Var != null && (ql0Var = sm9Var.f) != null) {
                    op9 op9Var = xo9Var.a;
                    if (op9.A3(ql0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ql0Var.b;
                        co9 co9Var = op9Var.S3;
                        if (co9Var != null) {
                            co9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        op9Var.h3.O(true);
                        co9 co9Var2 = op9Var.S3;
                        if (co9Var2 != null) {
                            co9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
                fq9 fq9Var = (fq9) obj;
                ql0 ql0Var2 = fq9Var.a;
                if (ql0Var2 != null && (dq9Var = fq9Var.H) != null) {
                    ((kp9) dq9Var).a.q3.u(ql0Var2);
                    return;
                }
                return;
            case 12:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    k0a k0aVar = saveToGallerySettingsActivity.c;
                    l.put(k0aVar.d, k0aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 13:
                ((o1a) obj).onBackPressed();
                return;
            case 14:
                ((e34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 15:
                ((gi5) obj).dismiss();
                return;
            case 16:
                c3a c3aVar = (c3a) ((ry0) obj).d;
                Activity activity = c3aVar.G;
                e eVar2 = c3aVar.H;
                int i2 = u71.i1;
                if (eVar2 != null && activity != null) {
                    final u71 u71Var = new u71((byte) 1, activity, false);
                    u71Var.u0 = false;
                    u71Var.t0 = false;
                    int i3 = svb.d6;
                    u71Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(svb.f0(svb.w0(svb.i6, u71Var.H0), 1, -1));
                    qwb.s(imageView, svb.yj, u71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            u71 u71Var2 = u71Var;
                            switch (b2) {
                                case 0:
                                    u71Var2.dismiss();
                                    return;
                                default:
                                    u71Var2.dismiss();
                                    ss3 q = ss3.q(u71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new os3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = ul.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, n0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    qab qabVar = new qab(activity, u71Var.a);
                    qabVar.setStickerNum(9);
                    qabVar.getImageReceiver().M(1);
                    linearLayout.addView(qabVar, n0f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = svb.j5;
                    qwb.X(textView, i4, null);
                    gu2.q(20.0f, 1, 2131751304, textView, null);
                    linearLayout.addView(textView, n0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    qwb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(fg6.a0("DownloadedFilesMessage", null, 2131751303, new Object[0]));
                    linearLayout.addView(textView2, n0f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(ul.o());
                    textView3.setText(fg6.M0(2131748441, null));
                    qwb.X(textView3, svb.Hi, null);
                    int M2 = ul.M(8.0f);
                    int i5 = svb.Di;
                    int x0 = svb.x0(null, i5, false);
                    int o = qo2.o(svb.x0(null, i3, false), 120);
                    kg0 i0 = svb.i0(M2, M2, M2, M2, x0, o, o);
                    mwb M3 = qwb.M(i5);
                    mwb g = qwb.g(i3, 120);
                    textView3.setBackground(i0);
                    qwb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, n0f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(ul.o());
                    textView4.setText(fg6.M0(2131752051, null));
                    qwb.X(textView4, i5, null);
                    int M4 = ul.M(8.0f);
                    int o2 = qo2.o(svb.x0(null, i5, false), 120);
                    kg0 i02 = svb.i0(M4, M4, M4, M4, 0, o2, o2);
                    mwb g2 = qwb.g(i5, 120);
                    textView4.setBackground(i02);
                    qwb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, n0f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    u71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new og3(u71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            u71 u71Var2 = u71Var;
                            switch (b2) {
                                case 0:
                                    u71Var2.dismiss();
                                    return;
                                default:
                                    u71Var2.dismiss();
                                    ss3 q = ss3.q(u71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new os3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    u71Var.show();
                    return;
                }
                return;
            case 17:
                bu0 bu0Var = ((e3a) obj).d;
                bu0Var.setText("");
                ul.G3(bu0Var);
                return;
            case 18:
                new tr8(((r3a) obj).b, 24, true).show();
                return;
            case 19:
                ((q4a) obj).R(false);
                return;
            case 20:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                k97 k97Var = secretMediaViewer.g0;
                if (k97Var != null) {
                    TLRPC.Message message = k97Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        uk5 uk5Var = secretMediaViewer.r;
                        if (uk5Var.W) {
                            uk5Var.f(true);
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
                f9a f9aVar = (f9a) obj;
                if (f9aVar.R1 instanceof TLRPC.User) {
                    g61 g61Var2 = f9aVar.Y1;
                    if (!g61Var2.R) {
                        g61Var2.setLoading(true);
                        f9aVar.T0((TLRPC.User) f9aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                Runnable runnable = ((z9a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                lba lbaVar = (lba) obj;
                dk dkVar = lbaVar.u1.a;
                dk dkVar2 = dk.b;
                if (dkVar == dkVar2) {
                    dkVar2 = dk.a;
                }
                lbaVar.z0(ck.j(0L, dkVar2), true, false, true);
                lbaVar.i1.setText("");
                return;
            case 24:
                SessionsActivity sessionsActivity = ((dia) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        rb1.j0(sessionsActivity.getParentActivity(), 2, new bia(sessionsActivity));
                        return;
                    }
                }
                return;
            case 25:
                zla zlaVar = (zla) ((iy3) obj).w;
                ArrayList arrayList = zlaVar.s;
                if (!arrayList.isEmpty()) {
                    zlaVar.r = TextUtils.join(" ", arrayList).toString();
                    zlaVar.n = false;
                    zlaVar.d();
                    zlaVar.x = null;
                    if (zlaVar.b != 0) {
                        zlaVar.b = (byte) 0;
                        yla ylaVar = zlaVar.I;
                        if (ylaVar != null) {
                            ((cj3) ylaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 26:
                e eVar3 = ((apa) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 27:
                ((kna) obj).run();
                return;
            case 28:
                tqa tqaVar = (tqa) obj;
                if (tqaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    qqa qqaVar = tqaVar.d;
                    int i6 = tqaVar.c[intValue2];
                    k97 k97Var2 = tqaVar.b[intValue2];
                    gk4 gk4Var = ((ek4) ((in6) qqaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = gk4.t0;
                    gk4Var.e(i6, tqaVar, k97Var2, intValue2);
                    return;
                }
                return;
            default:
                dta dtaVar = (dta) obj;
                if (!dtaVar.y.f && dtaVar.E.f) {
                    if (dtaVar.x.f) {
                        ata ataVar = dtaVar.a;
                        int i7 = dtaVar.b;
                        d6 d6Var = ataVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i7);
                            return;
                        }
                        return;
                    } else if (dtaVar.c == cta.b) {
                        ul.C3(4.0f, dtaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
