package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_aicompose_createTone;
import org.telegram.tlgen.TLMethod_aicompose_updateTone;
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class t implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public t(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        String str;
        String str2;
        Bitmap bitmap;
        String str3;
        ?? r8;
        String str4;
        int i;
        int i2;
        int N;
        boolean z2;
        byte b = this.a;
        int i3 = -1;
        int i4 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new lv8(42, (k0c) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final k0c k0cVar = (k0c) obj;
                bx3 bx3Var = s0Var.S1;
                bx3 bx3Var2 = s0Var.R1;
                yi2 yi2Var = s0Var.U1;
                l61 l61Var = s0Var.X1;
                if (!l61Var.R) {
                    if (!l61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.U0();
                            return;
                        }
                        return;
                    }
                    l61Var.setLoading(true);
                    if (s0Var.a2 != null) {
                        TLMethod_aicompose_updateTone tLMethod_aicompose_updateTone = new TLMethod_aicompose_updateTone();
                        tLMethod_aicompose_updateTone.flags |= 1;
                        tLMethod_aicompose_updateTone.display_author = yi2Var.a.q;
                        tLMethod_aicompose_updateTone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                        tLMethod_aicompose_updateTone.flags |= 2;
                        tLMethod_aicompose_updateTone.emoji_id = s0Var.Y1.longValue();
                        tLMethod_aicompose_updateTone.flags |= 4;
                        tLMethod_aicompose_updateTone.title = bx3Var2.getText().toString();
                        tLMethod_aicompose_updateTone.flags |= 8;
                        tLMethod_aicompose_updateTone.prompt = bx3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(tLMethod_aicompose_updateTone, new tc((byte) 0), new vpc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                k0c k0cVar2 = k0cVar;
                                s0 s0Var2 = s0Var;
                                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                switch (b2) {
                                    case 0:
                                        s0Var2.X1.setLoading(false);
                                        if (aiComposeTone != null) {
                                            h hVar = s0Var2.c2;
                                            if (hVar != null) {
                                                hVar.a(aiComposeTone);
                                            }
                                            s0Var2.dismiss();
                                            return;
                                        } else if (tL_error != null) {
                                            vu8.v(s0Var2.W1, k0cVar2, tL_error, false);
                                            return;
                                        } else {
                                            return;
                                        }
                                    default:
                                        s0Var2.X1.setLoading(false);
                                        if (aiComposeTone != null) {
                                            s0Var2.dismiss();
                                            h hVar2 = s0Var2.b2;
                                            if (hVar2 != null) {
                                                hVar2.a(aiComposeTone);
                                                return;
                                            }
                                            return;
                                        } else if (tL_error != null) {
                                            boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                            FrameLayout frameLayout = s0Var2.W1;
                                            if (equalsIgnoreCase) {
                                                b1.n1(new j41(frameLayout, k0cVar2), s0Var2.a);
                                                return;
                                            } else {
                                                vu8.v(frameLayout, k0cVar2, tL_error, false);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    }
                    TLMethod_aicompose_createTone tLMethod_aicompose_createTone = new TLMethod_aicompose_createTone();
                    tLMethod_aicompose_createTone.display_author = yi2Var.a.q;
                    tLMethod_aicompose_createTone.emoji_id = s0Var.Y1.longValue();
                    tLMethod_aicompose_createTone.title = bx3Var2.getText().toString();
                    tLMethod_aicompose_createTone.prompt = bx3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(tLMethod_aicompose_createTone, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            k0c k0cVar2 = k0cVar;
                            s0 s0Var2 = s0Var;
                            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            switch (b2) {
                                case 0:
                                    s0Var2.X1.setLoading(false);
                                    if (aiComposeTone != null) {
                                        h hVar = s0Var2.c2;
                                        if (hVar != null) {
                                            hVar.a(aiComposeTone);
                                        }
                                        s0Var2.dismiss();
                                        return;
                                    } else if (tL_error != null) {
                                        vu8.v(s0Var2.W1, k0cVar2, tL_error, false);
                                        return;
                                    } else {
                                        return;
                                    }
                                default:
                                    s0Var2.X1.setLoading(false);
                                    if (aiComposeTone != null) {
                                        s0Var2.dismiss();
                                        h hVar2 = s0Var2.b2;
                                        if (hVar2 != null) {
                                            hVar2.a(aiComposeTone);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error != null) {
                                        boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                        FrameLayout frameLayout = s0Var2.W1;
                                        if (equalsIgnoreCase) {
                                            b1.n1(new j41(frameLayout, k0cVar2), s0Var2.a);
                                            return;
                                        } else {
                                            vu8.v(frameLayout, k0cVar2, tL_error, false);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                            }
                        }
                    });
                    return;
                }
                return;
            case 2:
                ((cqc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = qi3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !moc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == znc.h(p5Var.a).e()) {
                            z = true;
                            bundle.putBoolean("my_profile", true);
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                        bundle.putLong("chat_id", -n);
                    }
                    bundle.putBoolean("open_gifts", z);
                    T.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                return;
            case 4:
                t7 t7Var = (t7) obj2;
                s7 s7Var = (s7) obj;
                int indexOf = t7Var.h0.indexOf(s7Var.getFilter());
                if (t7Var.i0 != indexOf) {
                    t7Var.i0 = indexOf;
                    t7Var.E();
                    return;
                } else if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    }
                    ml4 filter = s7Var.getFilter();
                    t7Var.J(filter);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.j(filter);
                        t7Var.I.l(t7Var.e);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 5:
                r7 r7Var = (r7) obj2;
                t7 t7Var2 = (t7) obj;
                if (t7Var2.y() && r7Var.f) {
                    if (!t7Var2.U) {
                        t7Var2.U = true;
                        t7Var2.r();
                    } else {
                        return;
                    }
                }
                s6 s6Var = t7Var2.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var = t7Var2.Q;
                if (o7Var != null) {
                    o7Var.k(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((eu) obj).run();
                ibVar.x.g3.O(true);
                return;
            case 7:
                ((fc) obj2).H0((Context) obj);
                return;
            case 8:
                de deVar = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar = deVar.n0;
                    if (vdVar != null) {
                        vdVar.u(deVar, -1);
                    }
                    if (deVar.k0) {
                        deVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                de deVar2 = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar2 = deVar2.p0;
                    if (vdVar2 != null) {
                        vdVar2.u(deVar2, -2);
                    }
                    if (deVar2.k0) {
                        deVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                de deVar3 = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar3 = deVar3.t0;
                    if (vdVar3 != null) {
                        vdVar3.u(deVar3, -2);
                    }
                    if (deVar3.k0) {
                        deVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                de deVar4 = (de) obj2;
                if (!((ld) obj).a) {
                    pt9 pt9Var = deVar4.r0;
                    if (pt9Var != null) {
                        pt9Var.u(deVar4, -2);
                    }
                    if (deVar4.k0) {
                        deVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((ry0) ((mnd) obj2).b).w0.run();
                ((cqc) obj).a(null);
                return;
            case 13:
                t7 t7Var3 = (t7) obj2;
                ak akVar = (ak) obj;
                t7Var3.U(null, null);
                t7Var3.O(akVar.d, false);
                t7Var3.setupPopupRadialSelectors(akVar.f);
                t7Var3.I(akVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.J0.run();
                ((t93) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((dj2) view).c(z3, true);
                ((fh) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((ey0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                px pxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.i0.a0) {
                            if (oVar.j0 != null) {
                                qw0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = vw0.r(str2);
                                ib ibVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = wi6.M0(2131742300, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                eu euVar = new eu(oVar, r, (byte) 0);
                                rd rdVar = new rd(oVar, mVar, activity, (byte) 1);
                                ut utVar = new ut(oVar, (byte) 1);
                                ut utVar2 = new ut(oVar, (byte) 2);
                                c0 c0Var = new c0(oVar, r, mVar, (byte) 6);
                                za zaVar = ibVar2.x;
                                ImageView imageView = ibVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232208);
                                    imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.I, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = ibVar2.r;
                                textView.setText(sy3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = s11.x(parse, r8, r8, s11.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        zf4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = ibVar2.s;
                                i4 = 0;
                                textView2.setText(sy3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                ibVar2.M = rdVar;
                                ibVar2.N = utVar;
                                ibVar2.O = utVar2;
                                ibVar2.e.setOnClickListener(new t(ibVar2, euVar, (byte) 6));
                                ibVar2.n.setOnClickListener(c0Var);
                                ibVar2.b = false;
                                ibVar2.setInput(null);
                                zaVar.g3.O(true);
                                zaVar.B0(0);
                            }
                            tu tuVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 3);
                            cu0 cu0Var = tuVar.c0;
                            cu0Var.setText("");
                            cu0Var.setSelection(i4, cu0Var.getText().length());
                            cu0Var.setScrollX(i4);
                            tuVar.w0 = y0Var;
                            tuVar.k(true);
                            return;
                        }
                        return;
                    } else if (pxVar != null) {
                        iza izaVar = new iza(activity);
                        izaVar.a = 1;
                        izaVar.s = -bm.M(32.0f);
                        mVar.d.v0(izaVar);
                        return;
                    } else {
                        mVar.b.E0(0);
                        return;
                    }
                }
                return;
            case 18:
                bv bvVar = (bv) obj2;
                up5 up5Var = (up5) obj;
                if (bvVar.h == 0) {
                    bvVar.a(1, true);
                    int i5 = ((o) up5Var).Y;
                    TLRPC.Chat chat = up5Var.n;
                    TLMethod_channels_joinChannel tLMethod_channels_joinChannel = new TLMethod_channels_joinChannel();
                    tLMethod_channels_joinChannel.channel = pk7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tLMethod_channels_joinChannel, new f(bvVar, i5, tLMethod_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                p30 p30Var = (p30) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.y().r0;
                int i6 = 0;
                while (true) {
                    if (i6 < 3) {
                        if (f - 0.1f <= fArr[i6]) {
                            i3 = i6;
                        } else {
                            i6++;
                        }
                    }
                }
                int i7 = i3 + 1;
                if (i7 >= 3) {
                    i7 = 0;
                }
                MediaController.y().k0(true, fArr[i7]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - p30Var.F2 > 300) {
                    int i8 = pk7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    pk7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && p30Var.b != null) {
                        ?? jn5Var = new jn5(5, null, p30Var.getContext(), false);
                        p30Var.E2 = jn5Var;
                        jn5Var.setExtraTranslationY(bm.M(6.0f));
                        p30Var.E2.setText(wi6.M0(2131744750, null));
                        p30Var.t1.addView(p30Var.E2, o6f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        p30Var.E2.c(p30Var.K1);
                    }
                }
                p30Var.F2 = currentTimeMillis;
                return;
            case 20:
                ((g16) obj).v();
                ((p30) obj2).F0(6);
                return;
            case 21:
                et6 et6Var = (et6) obj;
                p30 p30Var2 = (p30) ((g30) obj2).G;
                int i9 = p30Var2.a;
                LaunchActivity launchActivity = p30Var2.v2;
                ArrayList arrayList = (ArrayList) pk7.u1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(et6Var.getText().toString())) {
                    String charSequence = et6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof om3) {
                        om3 om3Var = (om3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) om3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!om3Var.n2 && (i2 > 10 || om3Var.L)) {
                            if (!om3Var.l2) {
                                om3Var.y = 3;
                                om3Var.Y.r.setText(charSequence);
                                om3Var.Y.r.setSelection(charSequence.length());
                            } else {
                                om3Var.Y.r.setText(charSequence);
                                om3Var.Y.r.setSelection(charSequence.length());
                                ul3 ul3Var = om3Var.D0;
                                if (ul3Var != null && (N = ul3Var.N(3)) >= 0 && om3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    om3Var.D0.getTabsView().f(N, N);
                                }
                            }
                            p30Var2.dismiss();
                            return;
                        }
                    }
                    om3 om3Var2 = new om3(null);
                    om3Var2.p2 = charSequence;
                    om3Var2.y = 3;
                    launchActivity.v0(om3Var2, false, false);
                    p30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                xc0 xc0Var = (xc0) obj2;
                ((boolean[]) obj)[0] = true;
                xc0Var.J.H1(xc0Var.e0);
                xc0Var.R.dismiss();
                return;
            case 23:
                md0 md0Var = (md0) obj2;
                md0Var.b(false);
                md0Var.e.h((nd0) obj);
                return;
            case 24:
                ((fu0) obj2).s0((Context) obj, view);
                return;
            case 25:
                by0 by0Var = (by0) obj2;
                sq0 sq0Var = (sq0) obj;
                if (sq0Var.c()) {
                    sq0Var.a();
                } else {
                    File file = sq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = sq0Var.d;
                        bm.w2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                    }
                }
                g16 g16Var = by0Var.P0;
                if (g16Var != null) {
                    g16Var.v();
                    by0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                bm.g(((TL_account.TL_businessChatLink) obj2).link);
                j41.b0((zv1) obj).k(false).j();
                return;
            case 27:
                ((i81) ((g81) obj2).f).x0((dj2) obj);
                return;
            case 28:
                q81 q81Var = (q81) obj2;
                z81 z81Var = (z81) obj;
                v81 v81Var = q81Var.f.G;
                if (v81Var != null) {
                    v81Var.d(z81Var.c, z81Var.d, true);
                }
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            default:
                ta1 ta1Var = (ta1) obj2;
                qa1 qa1Var = (qa1) obj;
                ArrayList arrayList3 = qa1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull a2 = ta1Var.getMessagesController().a2(user.id);
                    ta1Var.L = user;
                    boolean z4 = qa1Var.e;
                    if (!z4 && (a2 == null || !a2.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    syc.m(user, z4, z2, ta1Var.getParentActivity(), null, ta1Var.getAccountInstance());
                    return;
                }
                boolean z5 = qa1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) qa1Var.c.get(0)).id;
                de deVar5 = new de(3, null, ta1Var.getParentActivity());
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                tLMethod_phone_getGroupCall.limit = ta1Var.getMessagesController().n4.L3.f();
                deVar5.setOnCancelListener(new z91(ta1Var, ta1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new y91(ta1Var, deVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                deVar5.r(600L);
                return;
        }
    }
}
