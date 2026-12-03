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
                new cq8(42, (rtb) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final rtb rtbVar = (rtb) obj;
                bw3 bw3Var = s0Var.S1;
                bw3 bw3Var2 = s0Var.R1;
                di2 di2Var = s0Var.U1;
                a61 a61Var = s0Var.X1;
                if (!a61Var.R) {
                    if (!a61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            return;
                        }
                        return;
                    }
                    a61Var.setLoading(true);
                    if (s0Var.a2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = di2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = s0Var.Y1.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = bw3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = bw3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                rtb rtbVar2 = rtbVar;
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
                                            np8.u(s0Var2.W1, rtbVar2, tL_error, false);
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
                                                b1.m1(new b41(frameLayout, rtbVar2), s0Var2.a);
                                                return;
                                            } else {
                                                np8.u(frameLayout, rtbVar2, tL_error, false);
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
                    createtone.title = bw3Var2.getText().toString();
                    createtone.prompt = bw3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new pc((byte) 0), new iic() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            rtb rtbVar2 = rtbVar;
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
                                        np8.u(s0Var2.W1, rtbVar2, tL_error, false);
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
                                            b1.m1(new b41(frameLayout, rtbVar2), s0Var2.a);
                                            return;
                                        } else {
                                            np8.u(frameLayout, rtbVar2, tL_error, false);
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
                ((pic) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = uh3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !lhc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == xgc.h(p5Var.a).e()) {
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
                    jk4 filter = q7Var.getFilter();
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
                    m7Var.k(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                fb fbVar = (fb) obj2;
                fbVar.b = true;
                ((rt) obj).run();
                fbVar.x.g3.O(true);
                return;
            case 7:
                ((cc) obj2).G0((Context) obj);
                return;
            case 8:
                pd pdVar = (pd) obj2;
                if (!((hd) obj).a) {
                    md mdVar = pdVar.n0;
                    if (mdVar != null) {
                        mdVar.n(pdVar, -1);
                    }
                    if (pdVar.k0) {
                        pdVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                pd pdVar2 = (pd) obj2;
                if (!((hd) obj).a) {
                    md mdVar2 = pdVar2.p0;
                    if (mdVar2 != null) {
                        mdVar2.n(pdVar2, -2);
                    }
                    if (pdVar2.k0) {
                        pdVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                pd pdVar3 = (pd) obj2;
                if (!((hd) obj).a) {
                    md mdVar3 = pdVar3.t0;
                    if (mdVar3 != null) {
                        mdVar3.n(pdVar3, -2);
                    }
                    if (pdVar3.k0) {
                        pdVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                pd pdVar4 = (pd) obj2;
                if (!((hd) obj).a) {
                    fo9 fo9Var = pdVar4.r0;
                    if (fo9Var != null) {
                        fo9Var.n(pdVar4, -2);
                    }
                    if (pdVar4.k0) {
                        pdVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((ky0) ((rfd) obj2).a).w0.run();
                ((pic) obj).a(null);
                return;
            case 13:
                r7 r7Var3 = (r7) obj2;
                nj njVar = (nj) obj;
                r7Var3.U(null, null);
                r7Var3.O(njVar.d, false);
                r7Var3.setupPopupRadialSelectors(njVar.f);
                r7Var3.I(njVar.e);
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
                ((sg) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((xx0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                ex exVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.i0.a0) {
                            if (oVar.j0 != null) {
                                kw0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = ow0.r(str2);
                                fb fbVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = of6.M0(2131742470, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                rt rtVar = new rt(oVar, r, (byte) 0);
                                st stVar = new st(oVar, mVar, activity, (byte) 0);
                                gt gtVar = new gt(oVar, (byte) 1);
                                gt gtVar2 = new gt(oVar, (byte) 2);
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
                                textView.setText(sx3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = k11.x(parse, r8, r8, k11.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        ue4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    ue4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = fbVar2.s;
                                i4 = 0;
                                textView2.setText(sx3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                fbVar2.M = stVar;
                                fbVar2.N = gtVar;
                                fbVar2.O = gtVar2;
                                fbVar2.e.setOnClickListener(new t(fbVar2, rtVar, (byte) 6));
                                fbVar2.n.setOnClickListener(c0Var);
                                fbVar2.b = false;
                                fbVar2.setInput(null);
                                waVar.g3.O(true);
                                waVar.z0(0);
                            }
                            iu iuVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 2);
                            vt0 vt0Var = iuVar.c0;
                            vt0Var.setText("");
                            vt0Var.setSelection(i4, vt0Var.getText().length());
                            vt0Var.setScrollX(i4);
                            iuVar.w0 = y0Var;
                            iuVar.k(true);
                            return;
                        }
                        return;
                    } else if (exVar != null) {
                        jta jtaVar = new jta(activity);
                        jtaVar.a = 1;
                        jtaVar.s = -ol.M(32.0f);
                        mVar.d.v0(jtaVar);
                        return;
                    } else {
                        mVar.b.C0(0);
                        return;
                    }
                }
                return;
            case 18:
                qu quVar = (qu) obj2;
                rm5 rm5Var = (rm5) obj;
                if (quVar.h == 0) {
                    quVar.a(1, true);
                    int i5 = ((o) rm5Var).Y;
                    TLRPC.Chat chat = rm5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = yg7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new f(quVar, i5, tL_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                f30 f30Var = (f30) obj2;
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
                MediaController.y().n0(true, fArr[i7]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - f30Var.F2 > 300) {
                    int i8 = yg7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    yg7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && f30Var.b != null) {
                        ?? fk5Var = new fk5(5, null, f30Var.getContext(), false);
                        f30Var.E2 = fk5Var;
                        fk5Var.setExtraTranslationY(ol.M(6.0f));
                        f30Var.E2.setText(of6.M0(2131744912, null));
                        f30Var.t1.addView(f30Var.E2, sye.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        f30Var.E2.c(f30Var.K1);
                    }
                }
                f30Var.F2 = currentTimeMillis;
                return;
            case 20:
                ((by5) obj).v();
                ((f30) obj2).E0(6);
                return;
            case 21:
                fp6 fp6Var = (fp6) obj;
                f30 f30Var2 = (f30) ((w20) obj2).G;
                int i9 = f30Var2.a;
                LaunchActivity launchActivity = f30Var2.v2;
                ArrayList arrayList = (ArrayList) yg7.s1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(fp6Var.getText().toString())) {
                    String charSequence = fp6Var.getText().toString();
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
                            f30Var2.dismiss();
                            return;
                        }
                    }
                    rl3 rl3Var2 = new rl3(null);
                    rl3Var2.p2 = charSequence;
                    rl3Var2.y = 3;
                    launchActivity.u0(rl3Var2, false, false);
                    f30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                lc0 lc0Var = (lc0) obj2;
                ((boolean[]) obj)[0] = true;
                lc0Var.K.G1(lc0Var.Z);
                lc0Var.T.dismiss();
                return;
            case 23:
                ad0 ad0Var = (ad0) obj2;
                ad0Var.b(false);
                ad0Var.e.j((bd0) obj);
                return;
            case 24:
                ((yt0) obj2).r0((Context) obj, view);
                return;
            case 25:
                ux0 ux0Var = (ux0) obj2;
                iq0 iq0Var = (iq0) obj;
                if (iq0Var.c()) {
                    iq0Var.a();
                } else {
                    File file = iq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = iq0Var.d;
                        ol.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                by5 by5Var = ux0Var.P0;
                if (by5Var != null) {
                    by5Var.v();
                    ux0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                ol.g(((TL_account.TL_businessChatLink) obj2).link);
                b41.b0((bw1) obj).k(false).j();
                return;
            case 27:
                ((x71) ((v71) obj2).f).w0((ii2) obj);
                return;
            case 28:
                f81 f81Var = (f81) obj2;
                n81 n81Var = (n81) obj;
                j81 j81Var = f81Var.f.G;
                if (j81Var != null) {
                    j81Var.h(n81Var.c, n81Var.d, true);
                }
                m8 m8Var = f81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            default:
                ia1 ia1Var = (ia1) obj2;
                fa1 fa1Var = (fa1) obj;
                ArrayList arrayList3 = fa1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = ia1Var.getMessagesController().Y1(user.id);
                    ia1Var.L = user;
                    boolean z4 = fa1Var.e;
                    if (!z4 && (Y1 == null || !Y1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    arc.m(user, z4, z2, ia1Var.getParentActivity(), null, ia1Var.getAccountInstance());
                    return;
                }
                boolean z5 = fa1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) fa1Var.c.get(0)).id;
                pd pdVar5 = new pd(3, null, ia1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = ia1Var.getMessagesController().l4.G3.f();
                pdVar5.setOnCancelListener(new n91(ia1Var, ia1Var.getConnectionsManager().sendRequest(getgroupcall, new m91(ia1Var, pdVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                pdVar5.q(600L);
                return;
        }
    }
}
