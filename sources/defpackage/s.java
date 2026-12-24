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
public final class s implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public s(Object obj, Object obj2, byte b) {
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
        ?? r9;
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
                new z19(42, (h8c) obj, ((a1) obj2).getContext()).show();
                return;
            case 1:
                final r0 r0Var = (r0) obj2;
                final h8c h8cVar = (h8c) obj;
                v04 v04Var = r0Var.V1;
                v04 v04Var2 = r0Var.U1;
                fl2 fl2Var = r0Var.X1;
                f81 f81Var = r0Var.a2;
                if (!f81Var.U) {
                    if (!f81Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            return;
                        }
                        return;
                    }
                    f81Var.setLoading(true);
                    if (r0Var.d2 != null) {
                        TLMethod_aicompose_updateTone tLMethod_aicompose_updateTone = new TLMethod_aicompose_updateTone();
                        tLMethod_aicompose_updateTone.flags |= 1;
                        tLMethod_aicompose_updateTone.display_author = fl2Var.a.q;
                        tLMethod_aicompose_updateTone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                        tLMethod_aicompose_updateTone.flags |= 2;
                        tLMethod_aicompose_updateTone.emoji_id = r0Var.b2.longValue();
                        tLMethod_aicompose_updateTone.flags |= 4;
                        tLMethod_aicompose_updateTone.title = v04Var2.getText().toString();
                        tLMethod_aicompose_updateTone.flags |= 8;
                        tLMethod_aicompose_updateTone.prompt = v04Var.getText().toString();
                        ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod_aicompose_updateTone, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                h8c h8cVar2 = h8cVar;
                                r0 r0Var2 = r0Var;
                                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                switch (b2) {
                                    case 0:
                                        r0Var2.a2.setLoading(false);
                                        if (aiComposeTone != null) {
                                            g gVar = r0Var2.f2;
                                            if (gVar != null) {
                                                gVar.a(aiComposeTone);
                                            }
                                            r0Var2.dismiss();
                                            return;
                                        } else if (tL_error != null) {
                                            j19.v(r0Var2.Z1, h8cVar2, tL_error, false);
                                            return;
                                        } else {
                                            return;
                                        }
                                    default:
                                        r0Var2.a2.setLoading(false);
                                        if (aiComposeTone != null) {
                                            r0Var2.dismiss();
                                            g gVar2 = r0Var2.e2;
                                            if (gVar2 != null) {
                                                gVar2.a(aiComposeTone);
                                                return;
                                            }
                                            return;
                                        } else if (tL_error != null) {
                                            boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                            FrameLayout frameLayout = r0Var2.Z1;
                                            if (equalsIgnoreCase) {
                                                a1.n1(new d61(frameLayout, h8cVar2), r0Var2.a);
                                                return;
                                            } else {
                                                j19.v(frameLayout, h8cVar2, tL_error, false);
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
                    tLMethod_aicompose_createTone.display_author = fl2Var.a.q;
                    tLMethod_aicompose_createTone.emoji_id = r0Var.b2.longValue();
                    tLMethod_aicompose_createTone.title = v04Var2.getText().toString();
                    tLMethod_aicompose_createTone.prompt = v04Var.getText().toString();
                    ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod_aicompose_createTone, new oc((byte) 0), new dyc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            h8c h8cVar2 = h8cVar;
                            r0 r0Var2 = r0Var;
                            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            switch (b2) {
                                case 0:
                                    r0Var2.a2.setLoading(false);
                                    if (aiComposeTone != null) {
                                        g gVar = r0Var2.f2;
                                        if (gVar != null) {
                                            gVar.a(aiComposeTone);
                                        }
                                        r0Var2.dismiss();
                                        return;
                                    } else if (tL_error != null) {
                                        j19.v(r0Var2.Z1, h8cVar2, tL_error, false);
                                        return;
                                    } else {
                                        return;
                                    }
                                default:
                                    r0Var2.a2.setLoading(false);
                                    if (aiComposeTone != null) {
                                        r0Var2.dismiss();
                                        g gVar2 = r0Var2.e2;
                                        if (gVar2 != null) {
                                            gVar2.a(aiComposeTone);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error != null) {
                                        boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                        FrameLayout frameLayout = r0Var2.Z1;
                                        if (equalsIgnoreCase) {
                                            a1.n1(new d61(frameLayout, h8cVar2), r0Var2.a);
                                            return;
                                        } else {
                                            j19.v(frameLayout, h8cVar2, tL_error, false);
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
                ((kyc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = km3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !uwc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == hwc.h(p5Var.a).e()) {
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
                int indexOf = t7Var.k0.indexOf(s7Var.getFilter());
                if (t7Var.l0 != indexOf) {
                    t7Var.l0 = indexOf;
                    t7Var.E();
                    return;
                } else if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    }
                    nq4 filter = s7Var.getFilter();
                    t7Var.J(filter);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.j(filter);
                        t7Var.L.l(t7Var.e);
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
                    if (!t7Var2.a0) {
                        t7Var2.a0 = true;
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
                o7 o7Var = t7Var2.T;
                if (o7Var != null) {
                    o7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((gv) obj).run();
                ibVar.x.j3.O(true);
                return;
            case 7:
                ((fc) obj2).O0((Context) obj);
                return;
            case 8:
                ef efVar = (ef) obj2;
                if (!((ne) obj).a) {
                    we weVar = efVar.q0;
                    if (weVar != null) {
                        weVar.y(efVar, -1);
                    }
                    if (efVar.n0) {
                        efVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ef efVar2 = (ef) obj2;
                if (!((ne) obj).a) {
                    we weVar2 = efVar2.s0;
                    if (weVar2 != null) {
                        weVar2.y(efVar2, -2);
                    }
                    if (efVar2.n0) {
                        efVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ef efVar3 = (ef) obj2;
                if (!((ne) obj).a) {
                    we weVar3 = efVar3.w0;
                    if (weVar3 != null) {
                        weVar3.y(efVar3, -2);
                    }
                    if (efVar3.n0) {
                        efVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ef efVar4 = (ef) obj2;
                if (!((ne) obj).a) {
                    j0a j0aVar = efVar4.u0;
                    if (j0aVar != null) {
                        j0aVar.y(efVar4, -2);
                    }
                    if (efVar4.n0) {
                        efVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((i01) ((fxd) obj2).b).z0.run();
                ((kyc) obj).a(null);
                return;
            case 13:
                t7 t7Var3 = (t7) obj2;
                bl blVar = (bl) obj;
                t7Var3.U(null, null);
                t7Var3.O(blVar.d, false);
                t7Var3.setupPopupRadialSelectors(blVar.f);
                t7Var3.I(blVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((ic3) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((jl2) view).c(z3, true);
                ((gi) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((vz0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                sy syVar = oVar.O;
                if (!oVar.l0.E0) {
                    m mVar = oVar.y0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.l0.d0) {
                            if (oVar.m0 != null) {
                                hy0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = my0.r(str2);
                                ib ibVar2 = oVar.m0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = xo6.M0(2131742269, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                gv gvVar = new gv(oVar, r, (byte) 0);
                                se seVar = new se(oVar, mVar, activity, (byte) 1);
                                wu wuVar = new wu(oVar, (byte) 1);
                                wu wuVar2 = new wu(oVar, (byte) 2);
                                b0 b0Var = new b0(oVar, r, mVar, (byte) 6);
                                za zaVar = ibVar2.x;
                                ImageView imageView = ibVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232209);
                                    imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.L, PorterDuff.Mode.SRC_IN));
                                    r9 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), bitmap));
                                    r9 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = ibVar2.r;
                                textView.setText(u24.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = m31.x(parse, r9, r9, m31.a(parse.getHost()), r9);
                                    } catch (Exception e) {
                                        tk4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    tk4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = ibVar2.s;
                                i4 = 0;
                                textView2.setText(u24.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                ibVar2.P = seVar;
                                ibVar2.Q = wuVar;
                                ibVar2.R = wuVar2;
                                ibVar2.e.setOnClickListener(new s(ibVar2, gvVar, (byte) 6));
                                ibVar2.n.setOnClickListener(b0Var);
                                ibVar2.b = false;
                                ibVar2.setInput(null);
                                zaVar.j3.O(true);
                                zaVar.B0(0);
                            }
                            vv vvVar = oVar.l0;
                            x0 x0Var = new x0(mVar, activity, (byte) 4);
                            ad adVar = vvVar.f0;
                            adVar.setText("");
                            adVar.setSelection(i4, adVar.getText().length());
                            adVar.setScrollX(i4);
                            vvVar.z0 = x0Var;
                            vvVar.k(true);
                            return;
                        }
                        return;
                    } else if (syVar != null) {
                        c7b c7bVar = new c7b(activity);
                        c7bVar.a = 1;
                        c7bVar.s = -cn.M(32.0f);
                        mVar.d.v0(c7bVar);
                        return;
                    } else {
                        mVar.b.E0(0);
                        return;
                    }
                }
                return;
            case 18:
                dw dwVar = (dw) obj2;
                iv5 iv5Var = (iv5) obj;
                if (dwVar.h == 0) {
                    dwVar.a(1, true);
                    int i5 = ((o) iv5Var).b0;
                    TLRPC.Chat chat = iv5Var.n;
                    TLMethod_channels_joinChannel tLMethod_channels_joinChannel = new TLMethod_channels_joinChannel();
                    tLMethod_channels_joinChannel.channel = pq7.j1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tLMethod_channels_joinChannel, new e(dwVar, i5, tLMethod_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                a50 a50Var = (a50) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.x().u0;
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
                MediaController.x().k0(true, fArr[i7]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - a50Var.I2 > 300) {
                    int i8 = pq7.g1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    pq7.g1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && a50Var.b != null) {
                        ?? xs5Var = new xs5(5, null, a50Var.getContext(), false);
                        a50Var.H2 = xs5Var;
                        xs5Var.setExtraTranslationY(cn.M(6.0f));
                        a50Var.H2.setText(xo6.M0(2131744719, null));
                        a50Var.w1.addView(a50Var.H2, mgf.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        a50Var.H2.c(a50Var.N1);
                    }
                }
                a50Var.I2 = currentTimeMillis;
                return;
            case 20:
                ((g76) obj).v();
                ((a50) obj2).F0(6);
                return;
            case 21:
                gz6 gz6Var = (gz6) obj;
                a50 a50Var2 = (a50) ((r40) obj2).J;
                int i9 = a50Var2.a;
                LaunchActivity launchActivity = a50Var2.y2;
                ArrayList arrayList = (ArrayList) pq7.v1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(gz6Var.getText().toString())) {
                    String charSequence = gz6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof gq3) {
                        gq3 gq3Var = (gq3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) gq3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!gq3Var.q2 && (i2 > 10 || gq3Var.O)) {
                            if (!gq3Var.o2) {
                                gq3Var.y = 3;
                                gq3Var.b0.r.setText(charSequence);
                                gq3Var.b0.r.setSelection(charSequence.length());
                            } else {
                                gq3Var.b0.r.setText(charSequence);
                                gq3Var.b0.r.setSelection(charSequence.length());
                                np3 np3Var = gq3Var.G0;
                                if (np3Var != null && (N = np3Var.N(3)) >= 0 && gq3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    gq3Var.G0.getTabsView().f(N, N);
                                }
                            }
                            a50Var2.dismiss();
                            return;
                        }
                    }
                    gq3 gq3Var2 = new gq3(null);
                    gq3Var2.s2 = charSequence;
                    gq3Var2.y = 3;
                    launchActivity.v0(gq3Var2, false, false);
                    a50Var2.dismiss();
                    return;
                }
                return;
            case 22:
                ie0 ie0Var = (ie0) obj2;
                ((boolean[]) obj)[0] = true;
                ie0Var.M.H1(ie0Var.h0);
                ie0Var.U.dismiss();
                return;
            case 23:
                xe0 xe0Var = (xe0) obj2;
                xe0Var.b(false);
                xe0Var.e.i((ye0) obj);
                return;
            case 24:
                ((wv0) obj2).z0((Context) obj, view);
                return;
            case 25:
                sz0 sz0Var = (sz0) obj2;
                ks0 ks0Var = (ks0) obj;
                if (ks0Var.c()) {
                    ks0Var.a();
                } else {
                    File file = ks0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = ks0Var.d;
                        cn.w2(file2, file2.getName(), null, LaunchActivity.O1, null, true);
                    }
                }
                g76 g76Var = sz0Var.S0;
                if (g76Var != null) {
                    g76Var.v();
                    sz0Var.S0 = null;
                    return;
                }
                return;
            case 26:
                cn.g(((TL_account.TL_businessChatLink) obj2).link);
                d61.b0((yx1) obj).k(false).j();
                return;
            case 27:
                ((da1) ((ba1) obj2).f).E0((jl2) obj);
                return;
            case 28:
                la1 la1Var = (la1) obj2;
                ta1 ta1Var = (ta1) obj;
                pa1 pa1Var = la1Var.f.J;
                if (pa1Var != null) {
                    pa1Var.h(ta1Var.c, ta1Var.d, true);
                }
                o8 o8Var = la1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            default:
                mc1 mc1Var = (mc1) obj2;
                jc1 jc1Var = (jc1) obj;
                ArrayList arrayList3 = jc1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull b2 = mc1Var.getMessagesController().b2(user.id);
                    mc1Var.O = user;
                    boolean z4 = jc1Var.e;
                    if (!z4 && (b2 == null || !b2.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    d8d.m(user, z4, z2, mc1Var.getParentActivity(), null, mc1Var.getAccountInstance());
                    return;
                }
                boolean z5 = jc1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) jc1Var.c.get(0)).id;
                ef efVar5 = new ef(3, null, mc1Var.getParentActivity());
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                tLMethod_phone_getGroupCall.limit = mc1Var.getMessagesController().r4.L3.f();
                efVar5.setOnCancelListener(new sb1(mc1Var, mc1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new rb1(mc1Var, efVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                efVar5.r(600L);
                return;
        }
    }
}
