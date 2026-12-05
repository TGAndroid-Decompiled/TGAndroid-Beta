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
        int M;
        boolean z2;
        byte b = this.a;
        int i3 = -1;
        int i4 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new mr8(42, (hvb) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final hvb hvbVar = (hvb) obj;
                dw3 dw3Var = s0Var.S1;
                dw3 dw3Var2 = s0Var.R1;
                di2 di2Var = s0Var.U1;
                b61 b61Var = s0Var.X1;
                if (!b61Var.R) {
                    if (!b61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            return;
                        }
                        return;
                    }
                    b61Var.setLoading(true);
                    if (s0Var.a2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = di2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = s0Var.Y1.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = dw3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = dw3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new qc((byte) 0), new yjc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                hvb hvbVar2 = hvbVar;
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
                                            xq8.u(s0Var2.W1, hvbVar2, tL_error, false);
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
                                                b1.m1(new c41(frameLayout, hvbVar2), s0Var2.a);
                                                return;
                                            } else {
                                                xq8.u(frameLayout, hvbVar2, tL_error, false);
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
                    createtone.display_author = di2Var.a.q;
                    createtone.emoji_id = s0Var.Y1.longValue();
                    createtone.title = dw3Var2.getText().toString();
                    createtone.prompt = dw3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new qc((byte) 0), new yjc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            hvb hvbVar2 = hvbVar;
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
                                        xq8.u(s0Var2.W1, hvbVar2, tL_error, false);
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
                                            b1.m1(new c41(frameLayout, hvbVar2), s0Var2.a);
                                            return;
                                        } else {
                                            xq8.u(frameLayout, hvbVar2, tL_error, false);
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
                ((fkc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = uh3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !bjc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == nic.h(p5Var.a).e()) {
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
                s7 s7Var = (s7) obj2;
                r7 r7Var = (r7) obj;
                int indexOf = s7Var.h0.indexOf(r7Var.getFilter());
                if (s7Var.i0 != indexOf) {
                    s7Var.i0 = indexOf;
                    s7Var.E();
                    return;
                } else if (r7Var.getFilter().h) {
                    if (!r7Var.a.f) {
                        r7Var.setSelectedForDelete(true);
                        return;
                    }
                    vk4 filter = r7Var.getFilter();
                    s7Var.J(filter);
                    o7 o7Var = s7Var.I;
                    if (o7Var != null) {
                        o7Var.j(filter);
                        s7Var.I.l(s7Var.e);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 5:
                q7 q7Var = (q7) obj2;
                s7 s7Var2 = (s7) obj;
                if (s7Var2.y() && q7Var.f) {
                    if (!s7Var2.U) {
                        s7Var2.U = true;
                        s7Var2.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = s7Var2.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
                n7 n7Var = s7Var2.Q;
                if (n7Var != null) {
                    n7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                fb fbVar = (fb) obj2;
                fbVar.b = true;
                ((st) obj).run();
                fbVar.x.g3.O(true);
                return;
            case 7:
                ((cc) obj2).G0((Context) obj);
                return;
            case 8:
                qd qdVar = (qd) obj2;
                if (!((id) obj).a) {
                    nd ndVar = qdVar.n0;
                    if (ndVar != null) {
                        ndVar.n(qdVar, -1);
                    }
                    if (qdVar.k0) {
                        qdVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qd qdVar2 = (qd) obj2;
                if (!((id) obj).a) {
                    nd ndVar2 = qdVar2.p0;
                    if (ndVar2 != null) {
                        ndVar2.n(qdVar2, -2);
                    }
                    if (qdVar2.k0) {
                        qdVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                qd qdVar3 = (qd) obj2;
                if (!((id) obj).a) {
                    nd ndVar3 = qdVar3.t0;
                    if (ndVar3 != null) {
                        ndVar3.n(qdVar3, -2);
                    }
                    if (qdVar3.k0) {
                        qdVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                qd qdVar4 = (qd) obj2;
                if (!((id) obj).a) {
                    lp9 lp9Var = qdVar4.r0;
                    if (lp9Var != null) {
                        lp9Var.n(qdVar4, -2);
                    }
                    if (qdVar4.k0) {
                        qdVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((ly0) ((ghd) obj2).a).w0.run();
                ((fkc) obj).a(null);
                return;
            case 13:
                s7 s7Var3 = (s7) obj2;
                oj ojVar = (oj) obj;
                s7Var3.U(null, null);
                s7Var3.O(ojVar.d, false);
                s7Var3.setupPopupRadialSelectors(ojVar.f);
                s7Var3.I(ojVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((c93) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((ii2) view).c(z3, true);
                ((tg) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((yx0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                fx fxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.i0.a0) {
                            if (oVar.j0 != null) {
                                lw0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = pw0.r(str2);
                                fb fbVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = ag6.M0(2131742425, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                st stVar = new st(oVar, r, (byte) 0);
                                tt ttVar = new tt(oVar, mVar, activity, (byte) 0);
                                ht htVar = new ht(oVar, (byte) 1);
                                ht htVar2 = new ht(oVar, (byte) 2);
                                c0 c0Var = new c0(oVar, r, mVar, (byte) 6);
                                wa waVar = fbVar2.x;
                                ImageView imageView = fbVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232202);
                                    imageView.setColorFilter(new PorterDuffColorFilter(fbVar2.I, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(fbVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = fbVar2.r;
                                textView.setText(ux3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = l11.x(parse, r8, r8, l11.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        ef4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = fbVar2.s;
                                i4 = 0;
                                textView2.setText(ux3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                fbVar2.M = ttVar;
                                fbVar2.N = htVar;
                                fbVar2.O = htVar2;
                                fbVar2.e.setOnClickListener(new t(fbVar2, stVar, (byte) 6));
                                fbVar2.n.setOnClickListener(c0Var);
                                fbVar2.b = false;
                                fbVar2.setInput(null);
                                waVar.g3.O(true);
                                waVar.z0(0);
                            }
                            ju juVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 2);
                            wt0 wt0Var = juVar.c0;
                            wt0Var.setText("");
                            wt0Var.setSelection(i4, wt0Var.getText().length());
                            wt0Var.setScrollX(i4);
                            juVar.w0 = y0Var;
                            juVar.k(true);
                            return;
                        }
                        return;
                    } else if (fxVar != null) {
                        xua xuaVar = new xua(activity);
                        xuaVar.a = 1;
                        xuaVar.s = -pl.M(32.0f);
                        mVar.d.v0(xuaVar);
                        return;
                    } else {
                        mVar.b.C0(0);
                        return;
                    }
                }
                return;
            case 18:
                ru ruVar = (ru) obj2;
                an5 an5Var = (an5) obj;
                if (ruVar.h == 0) {
                    ruVar.a(1, true);
                    int i5 = ((o) an5Var).Y;
                    TLRPC.Chat chat = an5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = kh7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new f(ruVar, i5, tL_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                g30 g30Var = (g30) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.z().r0;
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
                MediaController.z().o0(true, fArr[i7]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - g30Var.F2 > 300) {
                    int i8 = kh7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    kh7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && g30Var.b != null) {
                        ?? pk5Var = new pk5(5, null, g30Var.getContext(), false);
                        g30Var.E2 = pk5Var;
                        pk5Var.setExtraTranslationY(pl.M(6.0f));
                        g30Var.E2.setText(ag6.M0(2131744867, null));
                        g30Var.t1.addView(g30Var.E2, j0f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        g30Var.E2.c(g30Var.K1);
                    }
                }
                g30Var.F2 = currentTimeMillis;
                return;
            case 20:
                ((ny5) obj).v();
                ((g30) obj2).E0(6);
                return;
            case 21:
                rp6 rp6Var = (rp6) obj;
                g30 g30Var2 = (g30) ((x20) obj2).G;
                int i9 = g30Var2.a;
                LaunchActivity launchActivity = g30Var2.v2;
                ArrayList arrayList = (ArrayList) kh7.s1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(rp6Var.getText().toString())) {
                    String charSequence = rp6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof rl3) {
                        rl3 rl3Var = (rl3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) rl3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!rl3Var.n2 && (i2 > 10 || rl3Var.L)) {
                            if (!rl3Var.l2) {
                                rl3Var.y = 3;
                                rl3Var.Y.r.setText(charSequence);
                                rl3Var.Y.r.setSelection(charSequence.length());
                            } else {
                                rl3Var.Y.r.setText(charSequence);
                                rl3Var.Y.r.setSelection(charSequence.length());
                                yk3 yk3Var = rl3Var.D0;
                                if (yk3Var != null && (M = yk3Var.M(3)) >= 0 && rl3Var.D0.getTabsView().getCurrentTabId() != M) {
                                    rl3Var.D0.getTabsView().e(M, M);
                                }
                            }
                            g30Var2.dismiss();
                            return;
                        }
                    }
                    rl3 rl3Var2 = new rl3(null);
                    rl3Var2.p2 = charSequence;
                    rl3Var2.y = 3;
                    launchActivity.u0(rl3Var2, false, false);
                    g30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                mc0 mc0Var = (mc0) obj2;
                ((boolean[]) obj)[0] = true;
                mc0Var.K.F1(mc0Var.Z);
                mc0Var.T.dismiss();
                return;
            case 23:
                bd0 bd0Var = (bd0) obj2;
                bd0Var.b(false);
                bd0Var.e.j((cd0) obj);
                return;
            case 24:
                ((zt0) obj2).r0((Context) obj, view);
                return;
            case 25:
                vx0 vx0Var = (vx0) obj2;
                jq0 jq0Var = (jq0) obj;
                if (jq0Var.c()) {
                    jq0Var.a();
                } else {
                    File file = jq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = jq0Var.d;
                        pl.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                ny5 ny5Var = vx0Var.P0;
                if (ny5Var != null) {
                    ny5Var.v();
                    vx0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                pl.g(((TL_account.TL_businessChatLink) obj2).link);
                c41.b0((bw1) obj).k(false).j();
                return;
            case 27:
                ((y71) ((w71) obj2).f).w0((ii2) obj);
                return;
            case 28:
                g81 g81Var = (g81) obj2;
                o81 o81Var = (o81) obj;
                k81 k81Var = g81Var.f.G;
                if (k81Var != null) {
                    k81Var.i(o81Var.c, o81Var.d, true);
                }
                n8 n8Var = g81Var.a;
                if (n8Var != null) {
                    n8Var.d(true);
                    return;
                }
                return;
            default:
                ja1 ja1Var = (ja1) obj2;
                ga1 ga1Var = (ga1) obj;
                ArrayList arrayList3 = ga1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = ja1Var.getMessagesController().Y1(user.id);
                    ja1Var.L = user;
                    boolean z4 = ga1Var.e;
                    if (!z4 && (Y1 == null || !Y1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    psc.m(user, z4, z2, ja1Var.getParentActivity(), null, ja1Var.getAccountInstance());
                    return;
                }
                boolean z5 = ga1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) ga1Var.c.get(0)).id;
                qd qdVar5 = new qd(3, null, ja1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = ja1Var.getMessagesController().n4.H3.f();
                qdVar5.setOnCancelListener(new o91(ja1Var, ja1Var.getConnectionsManager().sendRequest(getgroupcall, new n91(ja1Var, qdVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                qdVar5.q(600L);
                return;
        }
    }
}
