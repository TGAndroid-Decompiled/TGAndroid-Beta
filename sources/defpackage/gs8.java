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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class gs8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public gs8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xk0 xk0Var;
        wn9 wn9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                vh2 vh2Var = (vh2) view;
                int intValue = ((Integer) vh2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                vh2Var.c(z, true);
                return;
            case 1:
                rs8 rs8Var = (rs8) obj;
                if (!rs8Var.a) {
                    if (rs8Var.y == 0 && rs8Var.E) {
                        ((Activity) rs8Var.getContext()).startActivityForResult(((MediaProjectionManager) rs8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        rs8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 2:
                mpc mpcVar = (mpc) obj;
                if (!mpcVar.a) {
                    if (mpcVar.x == 0) {
                        ((Activity) mpcVar.getContext()).startActivityForResult(((MediaProjectionManager) mpcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        mpcVar.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                ((k09) obj).dismiss();
                return;
            case 4:
                z19 z19Var = (z19) obj;
                ProxyListActivity proxyListActivity = z19Var.s;
                uja ujaVar = z19Var.d;
                ?? eVar = new e(null);
                eVar.e = new oha[3];
                eVar.f = new lqb[2];
                eVar.s = new y69[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new c29(eVar, (byte) 0);
                eVar.K = ujaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 5:
                ((q39) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 6:
                hg9 hg9Var = (hg9) obj;
                o51 o51Var = hg9Var.s;
                if (o51Var.e0 && !o51Var.R) {
                    o51Var.setLoading(true);
                    ig9 ig9Var = hg9Var.w;
                    CharSequence text = ((TextView) hg9Var.h.b).getText();
                    byte[] bArr = hg9Var.d.option;
                    String charSequence = hg9Var.n.getText().toString();
                    int i = ig9.r1;
                    ig9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 7:
                eg9 eg9Var = (eg9) ((uo0) obj).e;
                if (eg9Var != null) {
                    eg9Var.run();
                    return;
                }
                return;
            case 8:
                ((rh9) obj).performClick();
                return;
            case 9:
                kk9 kk9Var = (kk9) obj;
                qm9 qm9Var = kk9Var.h;
                if (qm9Var != null && (xk0Var = kk9Var.f) != null) {
                    hn9 hn9Var = qm9Var.a;
                    if (hn9.z3(xk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
                        ul9 ul9Var = hn9Var.R3;
                        if (ul9Var != null) {
                            ul9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        hn9Var.g3.O(true);
                        ul9 ul9Var2 = hn9Var.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                yn9 yn9Var = (yn9) obj;
                xk0 xk0Var2 = yn9Var.a;
                if (xk0Var2 != null && (wn9Var = yn9Var.H) != null) {
                    ((dn9) wn9Var).a.p3.l(xk0Var2);
                    return;
                }
                return;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    by9 by9Var = saveToGallerySettingsActivity.c;
                    l.put(by9Var.d, by9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 12:
                ((fz9) obj).onBackPressed();
                return;
            case 13:
                ((f24) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 14:
                ((xg5) obj).dismiss();
                return;
            case 15:
                t0a t0aVar = (t0a) ((zx0) obj).d;
                Activity activity = t0aVar.G;
                e eVar2 = t0aVar.H;
                int i2 = c71.i1;
                if (eVar2 != null && activity != null) {
                    final c71 c71Var = new c71((byte) 1, activity, false);
                    c71Var.u0 = false;
                    c71Var.t0 = false;
                    int i3 = ctb.d6;
                    c71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(ctb.f0(ctb.v0(ctb.i6, c71Var.H0), 1, -1));
                    aub.s(imageView, ctb.Aj, c71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c71 c71Var2 = c71Var;
                            switch (b2) {
                                case 0:
                                    c71Var2.dismiss();
                                    return;
                                default:
                                    c71Var2.dismiss();
                                    tr3 q = tr3.q(c71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new pr3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = gl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, uxe.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    a8b a8bVar = new a8b(activity, c71Var.a);
                    a8bVar.setStickerNum(9);
                    a8bVar.getImageReceiver().M(1);
                    linearLayout.addView(a8bVar, uxe.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = ctb.j5;
                    aub.X(textView, i4, null);
                    et2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, uxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    aub.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(ve6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, uxe.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(gl.o());
                    textView3.setText(ve6.M0(2131748443, null));
                    aub.X(textView3, ctb.Ji, null);
                    int M2 = gl.M(8.0f);
                    int i5 = ctb.Fi;
                    int w0 = ctb.w0(null, i5, false);
                    int o = yn2.o(ctb.w0(null, i3, false), 120);
                    rf0 i0 = ctb.i0(M2, M2, M2, M2, w0, o, o);
                    wtb M3 = aub.M(i5);
                    wtb g = aub.g(i3, 120);
                    textView3.setBackground(i0);
                    aub.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, uxe.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(gl.o());
                    textView4.setText(ve6.M0(2131752050, null));
                    aub.X(textView4, i5, null);
                    int M4 = gl.M(8.0f);
                    int o2 = yn2.o(ctb.w0(null, i5, false), 120);
                    rf0 i02 = ctb.i0(M4, M4, M4, M4, 0, o2, o2);
                    wtb g2 = aub.g(i5, 120);
                    textView4.setBackground(i02);
                    aub.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, uxe.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    c71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new pf3(c71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            c71 c71Var2 = c71Var;
                            switch (b2) {
                                case 0:
                                    c71Var2.dismiss();
                                    return;
                                default:
                                    c71Var2.dismiss();
                                    tr3 q = tr3.q(c71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new pr3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    c71Var.show();
                    return;
                }
                return;
            case 16:
                jt0 jt0Var = ((v0a) obj).d;
                jt0Var.setText("");
                gl.F3(jt0Var);
                return;
            case 17:
                new np8(((j1a) obj).b, 24, true).show();
                return;
            case 18:
                ((i2a) obj).R(false);
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                a87 a87Var = secretMediaViewer.g0;
                if (a87Var != null) {
                    TLRPC.Message message = a87Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        lj5 lj5Var = secretMediaViewer.r;
                        if (lj5Var.W) {
                            lj5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 20:
                w6a w6aVar = (w6a) obj;
                if (w6aVar.R1 instanceof TLRPC.User) {
                    o51 o51Var2 = w6aVar.Y1;
                    if (!o51Var2.R) {
                        o51Var2.setLoading(true);
                        w6aVar.T0((TLRPC.User) w6aVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                Runnable runnable = ((r7a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                c9a c9aVar = (c9a) obj;
                oj ojVar = c9aVar.u1.a;
                oj ojVar2 = oj.b;
                if (ojVar == ojVar2) {
                    ojVar2 = oj.a;
                }
                c9aVar.z0(nj.j(0L, ojVar2), true, false, true);
                c9aVar.i1.setText("");
                return;
            case 23:
                SessionsActivity sessionsActivity = ((vfa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        za1.i0(sessionsActivity.getParentActivity(), 2, new tfa(sessionsActivity));
                        return;
                    }
                }
                return;
            case 24:
                qja qjaVar = (qja) ((ix3) obj).w;
                ArrayList arrayList = qjaVar.s;
                if (!arrayList.isEmpty()) {
                    qjaVar.r = TextUtils.join(" ", arrayList).toString();
                    qjaVar.n = false;
                    qjaVar.d();
                    qjaVar.x = null;
                    if (qjaVar.b != 0) {
                        qjaVar.b = (byte) 0;
                        pja pjaVar = qjaVar.I;
                        if (pjaVar != null) {
                            ((di3) pjaVar).f(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e eVar3 = ((qma) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 26:
                ((w0a) obj).run();
                return;
            case 27:
                joa joaVar = (joa) obj;
                if (joaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    goa goaVar = joaVar.d;
                    int i6 = joaVar.c[intValue2];
                    a87 a87Var2 = joaVar.b[intValue2];
                    aj4 aj4Var = ((yi4) ((fo3) goaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
                    aj4Var.e(i6, joaVar, a87Var2, intValue2);
                    return;
                }
                return;
            case 28:
                nqa nqaVar = (nqa) obj;
                if (!nqaVar.y.f) {
                    if (nqaVar.x.f) {
                        kqa kqaVar = nqaVar.a;
                        byte b2 = nqaVar.b;
                        d6 d6Var = kqaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(b2);
                            return;
                        }
                        return;
                    } else if (nqaVar.c == mqa.b) {
                        gl.B3(4.0f, nqaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ((ewa) obj).dismiss();
                return;
        }
    }
}
