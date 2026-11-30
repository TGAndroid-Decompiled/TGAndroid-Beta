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
public final class up8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public up8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        mk0 mk0Var;
        ml9 ml9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                bh2 bh2Var = (bh2) view;
                int intValue = ((Integer) bh2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                bh2Var.c(z, true);
                return;
            case 1:
                fq8 fq8Var = (fq8) obj;
                if (!fq8Var.a) {
                    if (fq8Var.y == 0 && fq8Var.E) {
                        ((Activity) fq8Var.getContext()).startActivityForResult(((MediaProjectionManager) fq8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        fq8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 2:
                ymc ymcVar = (ymc) obj;
                if (!ymcVar.a) {
                    if (ymcVar.x == 0) {
                        ((Activity) ymcVar.getContext()).startActivityForResult(((MediaProjectionManager) ymcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        ymcVar.a(false, true);
                        return;
                    }
                }
                return;
            case 3:
                ((yx8) obj).dismiss();
                return;
            case 4:
                nz8 nz8Var = (nz8) obj;
                ProxyListActivity proxyListActivity = nz8Var.s;
                jha jhaVar = nz8Var.d;
                ?? eVar = new e(null);
                eVar.e = new efa[3];
                eVar.f = new xnb[2];
                eVar.s = new q49[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new qz8(eVar, (byte) 0);
                eVar.K = jhaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 5:
                ((g19) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 6:
                wd9 wd9Var = (wd9) obj;
                d51 d51Var = wd9Var.s;
                if (d51Var.e0 && !d51Var.R) {
                    d51Var.setLoading(true);
                    xd9 xd9Var = wd9Var.w;
                    CharSequence text = ((TextView) wd9Var.h.b).getText();
                    byte[] bArr = wd9Var.d.option;
                    String charSequence = wd9Var.n.getText().toString();
                    int i = xd9.v1;
                    xd9Var.L0(text, bArr, charSequence);
                    return;
                }
                return;
            case 7:
                td9 td9Var = (td9) ((jo0) obj).e;
                if (td9Var != null) {
                    td9Var.run();
                    return;
                }
                return;
            case 8:
                ((gf9) obj).performClick();
                return;
            case 9:
                ai9 ai9Var = (ai9) obj;
                gk9 gk9Var = ai9Var.h;
                if (gk9Var != null && (mk0Var = ai9Var.f) != null) {
                    xk9 xk9Var = gk9Var.a;
                    if (xk9.w3(mk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        xk9Var.g3.O(true);
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ol9 ol9Var = (ol9) obj;
                mk0 mk0Var2 = ol9Var.a;
                if (mk0Var2 != null && (ml9Var = ol9Var.H) != null) {
                    ((tk9) ml9Var).a.p3.y(mk0Var2);
                    return;
                }
                return;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    rv9 rv9Var = saveToGallerySettingsActivity.c;
                    l.put(rv9Var.d, rv9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 12:
                ((ww9) obj).onBackPressed();
                return;
            case 13:
                ((f14) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 14:
                ((ve5) obj).dismiss();
                return;
            case 15:
                ky9 ky9Var = (ky9) ((ox0) obj).d;
                Activity activity = ky9Var.G;
                e eVar2 = ky9Var.H;
                int i2 = r61.m1;
                if (eVar2 != null && activity != null) {
                    final r61 r61Var = new r61((byte) 1, activity, false);
                    r61Var.w0 = false;
                    r61Var.v0 = false;
                    int i3 = pqb.d6;
                    r61Var.L(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(pqb.f0(pqb.v0(pqb.i6, r61Var.J0), 1, -1));
                    nrb.s(imageView, pqb.Aj, r61Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            r61 r61Var2 = r61Var;
                            switch (b2) {
                                case 0:
                                    r61Var2.dismiss();
                                    return;
                                default:
                                    r61Var2.dismiss();
                                    vq3 q = vq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new rq3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = gl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, que.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    p5b p5bVar = new p5b(activity, r61Var.a);
                    p5bVar.setStickerNum(9);
                    p5bVar.getImageReceiver().M(1);
                    linearLayout.addView(p5bVar, que.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = pqb.j5;
                    nrb.X(textView, i4, null);
                    ks2.r(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, que.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    nrb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(sc6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, que.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(gl.o());
                    textView3.setText(sc6.M0(2131748443, null));
                    nrb.X(textView3, pqb.Ji, null);
                    int M2 = gl.M(8.0f);
                    int i5 = pqb.Fi;
                    int w0 = pqb.w0(null, i5, false);
                    int o = en2.o(pqb.w0(null, i3, false), 120);
                    hf0 i0 = pqb.i0(M2, M2, M2, M2, w0, o, o);
                    jrb M3 = nrb.M(i5);
                    jrb g = nrb.g(i3, 120);
                    textView3.setBackground(i0);
                    nrb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, que.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(gl.o());
                    textView4.setText(sc6.M0(2131752050, null));
                    nrb.X(textView4, i5, null);
                    int M4 = gl.M(8.0f);
                    int o2 = en2.o(pqb.w0(null, i5, false), 120);
                    hf0 i02 = pqb.i0(M4, M4, M4, M4, 0, o2, o2);
                    jrb g2 = nrb.g(i5, 120);
                    textView4.setBackground(i02);
                    nrb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, que.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    r61Var.O = nestedScrollView;
                    textView3.setOnClickListener(new se3(r61Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            r61 r61Var2 = r61Var;
                            switch (b2) {
                                case 0:
                                    r61Var2.dismiss();
                                    return;
                                default:
                                    r61Var2.dismiss();
                                    vq3 q = vq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(308, new Object[0]);
                                    q.getMessagesStorage().a.c(new rq3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    r61Var.show();
                    return;
                }
                return;
            case 16:
                xs0 xs0Var = ((my9) obj).d;
                xs0Var.setText("");
                gl.F3(xs0Var);
                return;
            case 17:
                new an8(((zy9) obj).b, 24, true).show();
                return;
            case 18:
                ((zz9) obj).S(false);
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                y57 y57Var = secretMediaViewer.g0;
                if (y57Var != null) {
                    TLRPC.Message message = y57Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        jh5 jh5Var = secretMediaViewer.r;
                        if (jh5Var.W) {
                            jh5Var.f(true);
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
                m4a m4aVar = (m4a) obj;
                if (m4aVar.V1 instanceof TLRPC.User) {
                    d51 d51Var2 = m4aVar.c2;
                    if (!d51Var2.R) {
                        d51Var2.setLoading(true);
                        m4aVar.Z0((TLRPC.User) m4aVar.V1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                Runnable runnable = ((h5a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                s6a s6aVar = (s6a) obj;
                oj ojVar = s6aVar.y1.a;
                oj ojVar2 = oj.b;
                if (ojVar == ojVar2) {
                    ojVar2 = oj.a;
                }
                s6aVar.F0(nj.j(0L, ojVar2), true, false, true);
                s6aVar.m1.setText("");
                return;
            case 23:
                SessionsActivity sessionsActivity = ((lda) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        na1.h0(sessionsActivity.getParentActivity(), 2, new jda(sessionsActivity));
                        return;
                    }
                }
                return;
            case 24:
                fha fhaVar = (fha) ((hw3) obj).w;
                ArrayList arrayList = fhaVar.s;
                if (!arrayList.isEmpty()) {
                    fhaVar.r = TextUtils.join(" ", arrayList).toString();
                    fhaVar.n = false;
                    fhaVar.d();
                    fhaVar.x = null;
                    if (fhaVar.b != 0) {
                        fhaVar.b = (byte) 0;
                        eha ehaVar = fhaVar.I;
                        if (ehaVar != null) {
                            ((gh3) ehaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e eVar3 = ((eka) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            case 26:
                ((jz9) obj).run();
                return;
            case 27:
                wla wlaVar = (wla) obj;
                if (wlaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    ula ulaVar = wlaVar.d;
                    int i6 = wlaVar.c[intValue2];
                    y57 y57Var2 = wlaVar.b[intValue2];
                    vh4 vh4Var = ((th4) ((t05) ulaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
                    vh4Var.e(i6, wlaVar, y57Var2, intValue2);
                    return;
                }
                return;
            case 28:
                yna ynaVar = (yna) obj;
                if (!ynaVar.y.f) {
                    if (ynaVar.x.f) {
                        vna vnaVar = ynaVar.a;
                        boolean z2 = ynaVar.b;
                        d6 d6Var = vnaVar.f0;
                        if (d6Var != null) {
                            d6Var.b(z2 ? 1 : 0);
                            return;
                        }
                        return;
                    } else if (ynaVar.c == xna.b) {
                        gl.B3(4.0f, ynaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ((sta) obj).dismiss();
                return;
        }
    }
}
