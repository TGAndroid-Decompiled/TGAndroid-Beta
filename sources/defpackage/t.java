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
        int O;
        boolean z2;
        byte b = this.a;
        int i3 = -1;
        int i4 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new jn8(42, (wqb) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final wqb wqbVar = (wqb) obj;
                iv3 iv3Var = s0Var.W1;
                iv3 iv3Var2 = s0Var.V1;
                vh2 vh2Var = s0Var.Y1;
                c61 c61Var = s0Var.b2;
                if (!c61Var.R) {
                    if (!c61Var.e0) {
                        if (s0Var.c2 == null) {
                            s0Var.Z0();
                            return;
                        }
                        return;
                    }
                    c61Var.setLoading(true);
                    if (s0Var.e2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = vh2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = s0Var.c2.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = iv3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = iv3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new lc((byte) 0), new kfc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                wqb wqbVar2 = wqbVar;
                                s0 s0Var2 = s0Var;
                                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                switch (b2) {
                                    case 0:
                                        s0Var2.b2.setLoading(false);
                                        if (aiComposeTone != null) {
                                            h hVar = s0Var2.g2;
                                            if (hVar != null) {
                                                hVar.a(aiComposeTone);
                                            }
                                            s0Var2.dismiss();
                                            return;
                                        } else if (tL_error != null) {
                                            um8.u(s0Var2.a2, wqbVar2, tL_error, false);
                                            return;
                                        } else {
                                            return;
                                        }
                                    default:
                                        s0Var2.b2.setLoading(false);
                                        if (aiComposeTone != null) {
                                            s0Var2.dismiss();
                                            h hVar2 = s0Var2.f2;
                                            if (hVar2 != null) {
                                                hVar2.a(aiComposeTone);
                                                return;
                                            }
                                            return;
                                        } else if (tL_error != null) {
                                            boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                            FrameLayout frameLayout = s0Var2.a2;
                                            if (equalsIgnoreCase) {
                                                b1.s1(new d41(frameLayout, wqbVar2), s0Var2.a);
                                                return;
                                            } else {
                                                um8.u(frameLayout, wqbVar2, tL_error, false);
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
                    createtone.display_author = vh2Var.a.q;
                    createtone.emoji_id = s0Var.c2.longValue();
                    createtone.title = iv3Var2.getText().toString();
                    createtone.prompt = iv3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new lc((byte) 0), new kfc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            wqb wqbVar2 = wqbVar;
                            s0 s0Var2 = s0Var;
                            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                            switch (b2) {
                                case 0:
                                    s0Var2.b2.setLoading(false);
                                    if (aiComposeTone != null) {
                                        h hVar = s0Var2.g2;
                                        if (hVar != null) {
                                            hVar.a(aiComposeTone);
                                        }
                                        s0Var2.dismiss();
                                        return;
                                    } else if (tL_error != null) {
                                        um8.u(s0Var2.a2, wqbVar2, tL_error, false);
                                        return;
                                    } else {
                                        return;
                                    }
                                default:
                                    s0Var2.b2.setLoading(false);
                                    if (aiComposeTone != null) {
                                        s0Var2.dismiss();
                                        h hVar2 = s0Var2.f2;
                                        if (hVar2 != null) {
                                            hVar2.a(aiComposeTone);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error != null) {
                                        boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                        FrameLayout frameLayout = s0Var2.a2;
                                        if (equalsIgnoreCase) {
                                            b1.s1(new d41(frameLayout, wqbVar2), s0Var2.a);
                                            return;
                                        } else {
                                            um8.u(frameLayout, wqbVar2, tL_error, false);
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
                ((rfc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = fh3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !nec.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == aec.h(p5Var.a).e()) {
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
                r7 r7Var = (r7) obj2;
                q7 q7Var = (q7) obj;
                int indexOf = r7Var.h0.indexOf(q7Var.getFilter());
                if (r7Var.i0 != indexOf) {
                    r7Var.i0 = indexOf;
                    r7Var.E();
                    return;
                } else if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        return;
                    }
                    vi4 filter = q7Var.getFilter();
                    r7Var.J(filter);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.j(filter);
                        r7Var.I.l(r7Var.e);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 5:
                p7 p7Var = (p7) obj2;
                r7 r7Var2 = (r7) obj;
                if (r7Var2.y() && p7Var.f) {
                    if (!r7Var2.U) {
                        r7Var2.U = true;
                        r7Var2.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = r7Var2.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var = r7Var2.Q;
                if (m7Var != null) {
                    m7Var.j(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                fb fbVar = (fb) obj2;
                fbVar.b = true;
                ((fu) obj).run();
                fbVar.x.g3.O(true);
                return;
            case 7:
                ((cc) obj2).G0((Context) obj);
                return;
            case 8:
                ie ieVar = (ie) obj2;
                if (!((ae) obj).a) {
                    fe feVar = ieVar.n0;
                    if (feVar != null) {
                        feVar.v(ieVar, -1);
                    }
                    if (ieVar.k0) {
                        ieVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ie ieVar2 = (ie) obj2;
                if (!((ae) obj).a) {
                    fe feVar2 = ieVar2.p0;
                    if (feVar2 != null) {
                        feVar2.v(ieVar2, -2);
                    }
                    if (ieVar2.k0) {
                        ieVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ie ieVar3 = (ie) obj2;
                if (!((ae) obj).a) {
                    fe feVar3 = ieVar3.t0;
                    if (feVar3 != null) {
                        feVar3.v(ieVar3, -2);
                    }
                    if (ieVar3.k0) {
                        ieVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ie ieVar4 = (ie) obj2;
                if (!((ae) obj).a) {
                    pl9 pl9Var = ieVar4.r0;
                    if (pl9Var != null) {
                        pl9Var.v(ieVar4, -2);
                    }
                    if (ieVar4.k0) {
                        ieVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((my0) ((jcd) obj2).b).y0.run();
                ((rfc) obj).a(null);
                return;
            case 13:
                r7 r7Var3 = (r7) obj2;
                gk gkVar = (gk) obj;
                r7Var3.U(null, null);
                r7Var3.O(gkVar.d, false);
                r7Var3.setupPopupRadialSelectors(gkVar.f);
                r7Var3.I(gkVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((l83) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((ai2) view).c(z3, true);
                ((lh) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((zx0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                sx sxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.i0.a0) {
                            if (oVar.j0 != null) {
                                mw0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = qw0.r(str2);
                                fb fbVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = nd6.M0(2131742525, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                fu fuVar = new fu(oVar, r, (byte) 0);
                                gu guVar = new gu(oVar, mVar, activity, (byte) 0);
                                vt vtVar = new vt(oVar, (byte) 1);
                                vt vtVar2 = new vt(oVar, (byte) 2);
                                c0 c0Var = new c0(oVar, r, mVar, (byte) 6);
                                wa waVar = fbVar2.x;
                                ImageView imageView = fbVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232200);
                                    imageView.setColorFilter(new PorterDuffColorFilter(fbVar2.I, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(fbVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = fbVar2.r;
                                textView.setText(uw3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = m11.x(parse, r8, r8, m11.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        fd4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = fbVar2.s;
                                i4 = 0;
                                textView2.setText(uw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                fbVar2.M = guVar;
                                fbVar2.N = vtVar;
                                fbVar2.O = vtVar2;
                                fbVar2.e.setOnClickListener(new t(fbVar2, fuVar, (byte) 6));
                                fbVar2.n.setOnClickListener(c0Var);
                                fbVar2.b = false;
                                fbVar2.setInput(null);
                                waVar.g3.O(true);
                                waVar.x0(0);
                            }
                            wu wuVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 3);
                            wc wcVar = wuVar.c0;
                            wcVar.setText("");
                            wcVar.setSelection(i4, wcVar.getText().length());
                            wcVar.setScrollX(i4);
                            wuVar.w0 = y0Var;
                            wuVar.k(true);
                            return;
                        }
                        return;
                    } else if (sxVar != null) {
                        nqa nqaVar = new nqa(activity);
                        nqaVar.a = 1;
                        nqaVar.s = -hm.L(32.0f);
                        mVar.d.v0(nqaVar);
                        return;
                    } else {
                        mVar.b.A0(0);
                        return;
                    }
                }
                return;
            case 18:
                ev evVar = (ev) obj2;
                rk5 rk5Var = (rk5) obj;
                if (evVar.h == 0) {
                    evVar.a(1, true);
                    int i5 = ((o) rk5Var).Y;
                    TLRPC.Chat chat = rk5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ye7.j1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new f(evVar, i5, tL_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                i30 i30Var = (i30) obj2;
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
                if (currentTimeMillis - i30Var.J2 > 300) {
                    int i8 = ye7.g1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    ye7.g1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && i30Var.b != null) {
                        ?? fi5Var = new fi5(5, null, i30Var.getContext(), false);
                        i30Var.I2 = fi5Var;
                        fi5Var.setExtraTranslationY(hm.L(6.0f));
                        i30Var.I2.setText(nd6.M0(2131744894, null));
                        i30Var.x1.addView(i30Var.I2, dve.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        i30Var.I2.c(i30Var.O1);
                    }
                }
                i30Var.J2 = currentTimeMillis;
                return;
            case 20:
                ((bw5) obj).u();
                ((i30) obj2).K0(6);
                return;
            case 21:
                gn6 gn6Var = (gn6) obj;
                i30 i30Var2 = (i30) ((z20) obj2).G;
                int i9 = i30Var2.a;
                LaunchActivity launchActivity = i30Var2.z2;
                ArrayList arrayList = (ArrayList) ye7.t1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(gn6Var.getText().toString())) {
                    String charSequence = gn6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof bl3) {
                        bl3 bl3Var = (bl3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) bl3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!bl3Var.n2 && (i2 > 10 || bl3Var.L)) {
                            if (!bl3Var.l2) {
                                bl3Var.y = 3;
                                bl3Var.Y.r.setText(charSequence);
                                bl3Var.Y.r.setSelection(charSequence.length());
                            } else {
                                bl3Var.Y.r.setText(charSequence);
                                bl3Var.Y.r.setSelection(charSequence.length());
                                hk3 hk3Var = bl3Var.D0;
                                if (hk3Var != null && (O = hk3Var.O(3)) >= 0 && bl3Var.D0.getTabsView().getCurrentTabId() != O) {
                                    bl3Var.D0.getTabsView().e(O, O);
                                }
                            }
                            i30Var2.dismiss();
                            return;
                        }
                    }
                    bl3 bl3Var2 = new bl3(null);
                    bl3Var2.p2 = charSequence;
                    bl3Var2.y = 3;
                    launchActivity.u0(bl3Var2, false, false);
                    i30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                oc0 oc0Var = (oc0) obj2;
                ((boolean[]) obj)[0] = true;
                oc0Var.K.B1(oc0Var.Z);
                oc0Var.T.dismiss();
                return;
            case 23:
                dd0 dd0Var = (dd0) obj2;
                dd0Var.b(false);
                dd0Var.e.k((ed0) obj);
                return;
            case 24:
                ((au0) obj2).r0((Context) obj, view);
                return;
            case 25:
                wx0 wx0Var = (wx0) obj2;
                lq0 lq0Var = (lq0) obj;
                if (lq0Var.c()) {
                    lq0Var.a();
                } else {
                    File file = lq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = lq0Var.d;
                        hm.s2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                bw5 bw5Var = wx0Var.P0;
                if (bw5Var != null) {
                    bw5Var.u();
                    wx0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                hm.g(((TL_account.TL_businessChatLink) obj2).link);
                d41.b0((zv1) obj).k(false).j();
                return;
            case 27:
                ((z71) ((x71) obj2).f).w0((ai2) obj);
                return;
            case 28:
                h81 h81Var = (h81) obj2;
                q81 q81Var = (q81) obj;
                m81 m81Var = h81Var.f.G;
                if (m81Var != null) {
                    m81Var.g(q81Var.c, q81Var.d, true);
                }
                m8 m8Var = h81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            default:
                ka1 ka1Var = (ka1) obj2;
                ha1 ha1Var = (ha1) obj;
                ArrayList arrayList3 = ha1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Z1 = ka1Var.getMessagesController().Z1(user.id);
                    ka1Var.L = user;
                    boolean z4 = ha1Var.e;
                    if (!z4 && (Z1 == null || !Z1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    aoc.m(user, z4, z2, ka1Var.getParentActivity(), null, ka1Var.getAccountInstance());
                    return;
                }
                boolean z5 = ha1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) ha1Var.c.get(0)).id;
                ie ieVar5 = new ie(3, null, ka1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = ka1Var.getMessagesController().m4.E3.f();
                ieVar5.setOnCancelListener(new q91(ka1Var, ka1Var.getConnectionsManager().sendRequest(getgroupcall, new p91(ka1Var, ieVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                ieVar5.q(600L);
                return;
        }
    }
}
