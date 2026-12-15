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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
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
                new ut8(42, (cyb) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final cyb cybVar = (cyb) obj;
                ax3 ax3Var = s0Var.S1;
                ax3 ax3Var2 = s0Var.R1;
                yi2 yi2Var = s0Var.U1;
                o61 o61Var = s0Var.X1;
                if (!o61Var.R) {
                    if (!o61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            return;
                        }
                        return;
                    }
                    o61Var.setLoading(true);
                    if (s0Var.a2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = yi2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = s0Var.Y1.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = ax3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = ax3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                cyb cybVar2 = cybVar;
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
                                            ft8.v(s0Var2.W1, cybVar2, tL_error, false);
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
                                                b1.m1(new m41(frameLayout, cybVar2), s0Var2.a);
                                                return;
                                            } else {
                                                ft8.v(frameLayout, cybVar2, tL_error, false);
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
                    TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                    createtone.display_author = yi2Var.a.q;
                    createtone.emoji_id = s0Var.Y1.longValue();
                    createtone.title = ax3Var2.getText().toString();
                    createtone.prompt = ax3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new tc((byte) 0), new vmc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            cyb cybVar2 = cybVar;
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
                                        ft8.v(s0Var2.W1, cybVar2, tL_error, false);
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
                                            b1.m1(new m41(frameLayout, cybVar2), s0Var2.a);
                                            return;
                                        } else {
                                            ft8.v(frameLayout, cybVar2, tL_error, false);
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
                ((cnc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = si3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !wlc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == ilc.h(p5Var.a).e()) {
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
                    S.presentFragment(new ProfileActivity(bundle, null));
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
                    ql4 filter = s7Var.getFilter();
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
                    o7Var.l(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((eu) obj).run();
                ibVar.x.h3.O(true);
                return;
            case 7:
                ((fc) obj2).H0((Context) obj);
                return;
            case 8:
                de deVar = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar = deVar.n0;
                    if (vdVar != null) {
                        vdVar.o(deVar, -1);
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
                        vdVar2.o(deVar2, -2);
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
                        vdVar3.o(deVar3, -2);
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
                    ur9 ur9Var = deVar4.r0;
                    if (ur9Var != null) {
                        ur9Var.o(deVar4, -2);
                    }
                    if (deVar4.k0) {
                        deVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((vy0) ((ekd) obj2).a).w0.run();
                ((cnc) obj).a(null);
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
                ((y93) obj).onClick(null, intValue);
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
                ((iy0) obj).run();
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
                                uw0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = zw0.r(str2);
                                ib ibVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = ki6.M0(2131742383, null);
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
                                    imageView.setImageResource(2131232204);
                                    imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.I, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = ibVar2.r;
                                textView.setText(ry3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = v11.x(parse, r8, r8, v11.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        cg4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = ibVar2.s;
                                i4 = 0;
                                textView2.setText(ry3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                ibVar2.M = rdVar;
                                ibVar2.N = utVar;
                                ibVar2.O = utVar2;
                                ibVar2.e.setOnClickListener(new t(ibVar2, euVar, (byte) 6));
                                ibVar2.n.setOnClickListener(c0Var);
                                ibVar2.b = false;
                                ibVar2.setInput(null);
                                zaVar.h3.O(true);
                                zaVar.A0(0);
                            }
                            tu tuVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 3);
                            gu0 gu0Var = tuVar.c0;
                            gu0Var.setText("");
                            gu0Var.setSelection(i4, gu0Var.getText().length());
                            gu0Var.setScrollX(i4);
                            tuVar.w0 = y0Var;
                            tuVar.k(true);
                            return;
                        }
                        return;
                    } else if (pxVar != null) {
                        kxa kxaVar = new kxa(activity);
                        kxaVar.a = 1;
                        kxaVar.s = -bm.M(32.0f);
                        mVar.d.v0(kxaVar);
                        return;
                    } else {
                        mVar.b.D0(0);
                        return;
                    }
                }
                return;
            case 18:
                bv bvVar = (bv) obj2;
                jp5 jp5Var = (jp5) obj;
                if (bvVar.h == 0) {
                    bvVar.a(1, true);
                    int i5 = ((o) jp5Var).Y;
                    TLRPC.Chat chat = jp5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = oj7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new f(bvVar, i5, tL_channels_joinChannel, chat, (byte) 2));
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
                    int i8 = oj7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    oj7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && p30Var.b != null) {
                        ?? ym5Var = new ym5(5, null, p30Var.getContext(), false);
                        p30Var.E2 = ym5Var;
                        ym5Var.setExtraTranslationY(bm.M(6.0f));
                        p30Var.E2.setText(ki6.M0(2131744829, null));
                        p30Var.t1.addView(p30Var.E2, l3f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        p30Var.E2.c(p30Var.K1);
                    }
                }
                p30Var.F2 = currentTimeMillis;
                return;
            case 20:
                ((v06) obj).v();
                ((p30) obj2).E0(6);
                return;
            case 21:
                cs6 cs6Var = (cs6) obj;
                p30 p30Var2 = (p30) ((g30) obj2).G;
                int i9 = p30Var2.a;
                LaunchActivity launchActivity = p30Var2.v2;
                ArrayList arrayList = (ArrayList) oj7.s1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(cs6Var.getText().toString())) {
                    String charSequence = cs6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof om3) {
                        om3 om3Var = (om3) launchActivity.N().getLastFragment();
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
                                vl3 vl3Var = om3Var.D0;
                                if (vl3Var != null && (N = vl3Var.N(3)) >= 0 && om3Var.D0.getTabsView().getCurrentTabId() != N) {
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
                    launchActivity.u0(om3Var2, false, false);
                    p30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                xc0 xc0Var = (xc0) obj2;
                ((boolean[]) obj)[0] = true;
                xc0Var.J.G1(xc0Var.e0);
                xc0Var.R.dismiss();
                return;
            case 23:
                md0 md0Var = (md0) obj2;
                md0Var.b(false);
                md0Var.e.i((nd0) obj);
                return;
            case 24:
                ((ju0) obj2).s0((Context) obj, view);
                return;
            case 25:
                fy0 fy0Var = (fy0) obj2;
                uq0 uq0Var = (uq0) obj;
                if (uq0Var.c()) {
                    uq0Var.a();
                } else {
                    File file = uq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = uq0Var.d;
                        bm.v2(file2, file2.getName(), null, LaunchActivity.I1, null, true);
                    }
                }
                v06 v06Var = fy0Var.P0;
                if (v06Var != null) {
                    v06Var.v();
                    fy0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                bm.g(((TL_account.TL_businessChatLink) obj2).link);
                m41.b0((gw1) obj).k(false).j();
                return;
            case 27:
                ((l81) ((j81) obj2).f).x0((dj2) obj);
                return;
            case 28:
                t81 t81Var = (t81) obj2;
                c91 c91Var = (c91) obj;
                y81 y81Var = t81Var.f.G;
                if (y81Var != null) {
                    y81Var.c(c91Var.c, c91Var.d, true);
                }
                o8 o8Var = t81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            default:
                wa1 wa1Var = (wa1) obj2;
                ta1 ta1Var = (ta1) obj;
                ArrayList arrayList3 = ta1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = wa1Var.getMessagesController().Y1(user.id);
                    wa1Var.L = user;
                    boolean z4 = ta1Var.e;
                    if (!z4 && (Y1 == null || !Y1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    lvc.m(user, z4, z2, wa1Var.getParentActivity(), null, wa1Var.getAccountInstance());
                    return;
                }
                boolean z5 = ta1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) ta1Var.c.get(0)).id;
                de deVar5 = new de(3, null, wa1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = wa1Var.getMessagesController().n4.F3.f();
                deVar5.setOnCancelListener(new ca1(wa1Var, wa1Var.getConnectionsManager().sendRequest(getgroupcall, new ba1(wa1Var, deVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                deVar5.r(600L);
                return;
        }
    }
}
