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
                new m09(42, (f6c) obj, ((a1) obj2).getContext()).show();
                return;
            case 1:
                final r0 r0Var = (r0) obj2;
                final f6c f6cVar = (f6c) obj;
                nz3 nz3Var = r0Var.V1;
                nz3 nz3Var2 = r0Var.U1;
                ck2 ck2Var = r0Var.X1;
                f71 f71Var = r0Var.a2;
                if (!f71Var.U) {
                    if (!f71Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.T0();
                            return;
                        }
                        return;
                    }
                    f71Var.setLoading(true);
                    if (r0Var.d2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = ck2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = r0Var.b2.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = nz3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = nz3Var.getText().toString();
                        ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(updatetone, new tc((byte) 0), new rvc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                f6c f6cVar2 = f6cVar;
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
                                            wz8.v(r0Var2.Z1, f6cVar2, tL_error, false);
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
                                                a1.m1(new d51(frameLayout, f6cVar2), r0Var2.a);
                                                return;
                                            } else {
                                                wz8.v(frameLayout, f6cVar2, tL_error, false);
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
                    createtone.display_author = ck2Var.a.q;
                    createtone.emoji_id = r0Var.b2.longValue();
                    createtone.title = nz3Var2.getText().toString();
                    createtone.prompt = nz3Var.getText().toString();
                    ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(createtone, new tc((byte) 0), new rvc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            f6c f6cVar2 = f6cVar;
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
                                        wz8.v(r0Var2.Z1, f6cVar2, tL_error, false);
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
                                            a1.m1(new d51(frameLayout, f6cVar2), r0Var2.a);
                                            return;
                                        } else {
                                            wz8.v(frameLayout, f6cVar2, tL_error, false);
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
                ((yvc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = gl3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !muc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == ztc.h(p5Var.a).e()) {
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
                    hp4 filter = s7Var.getFilter();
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
                    o7Var.g(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((gu) obj).run();
                ibVar.x.k3.O(true);
                return;
            case 7:
                ((fc) obj2).O0((Context) obj);
                return;
            case 8:
                ee eeVar = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar = eeVar.q0;
                    if (wdVar != null) {
                        wdVar.p(eeVar, -1);
                    }
                    if (eeVar.n0) {
                        eeVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ee eeVar2 = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar2 = eeVar2.s0;
                    if (wdVar2 != null) {
                        wdVar2.p(eeVar2, -2);
                    }
                    if (eeVar2.n0) {
                        eeVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ee eeVar3 = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar3 = eeVar3.w0;
                    if (wdVar3 != null) {
                        wdVar3.p(eeVar3, -2);
                    }
                    if (eeVar3.n0) {
                        eeVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ee eeVar4 = (ee) obj2;
                if (!((md) obj).a) {
                    sy9 sy9Var = eeVar4.u0;
                    if (sy9Var != null) {
                        sy9Var.p(eeVar4, -2);
                    }
                    if (eeVar4.n0) {
                        eeVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((jz0) ((sud) obj2).b).z0.run();
                ((yvc) obj).a(null);
                return;
            case 13:
                t7 t7Var3 = (t7) obj2;
                bk bkVar = (bk) obj;
                t7Var3.U(null, null);
                t7Var3.O(bkVar.d, false);
                t7Var3.setupPopupRadialSelectors(bkVar.f);
                t7Var3.I(bkVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((eb3) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((gk2) view).c(z3, true);
                ((gh) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((wy0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                rx rxVar = oVar.O;
                if (!oVar.l0.E0) {
                    m mVar = oVar.y0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.l0.d0) {
                            if (oVar.m0 != null) {
                                ix0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = nx0.r(str2);
                                ib ibVar2 = oVar.m0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = on6.M0(2131742345, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                gu guVar = new gu(oVar, r, (byte) 0);
                                sd sdVar = new sd(oVar, mVar, activity, (byte) 1);
                                wt wtVar = new wt(oVar, (byte) 1);
                                wt wtVar2 = new wt(oVar, (byte) 2);
                                b0 b0Var = new b0(oVar, r, mVar, (byte) 6);
                                za zaVar = ibVar2.x;
                                ImageView imageView = ibVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232208);
                                    imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.L, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = ibVar2.r;
                                textView.setText(m14.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = l21.x(parse, r8, r8, l21.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        pj4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = ibVar2.s;
                                i4 = 0;
                                textView2.setText(m14.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                ibVar2.P = sdVar;
                                ibVar2.Q = wtVar;
                                ibVar2.R = wtVar2;
                                ibVar2.e.setOnClickListener(new s(ibVar2, guVar, (byte) 6));
                                ibVar2.n.setOnClickListener(b0Var);
                                ibVar2.b = false;
                                ibVar2.setInput(null);
                                zaVar.k3.O(true);
                                zaVar.B0(0);
                            }
                            vu vuVar = oVar.l0;
                            x0 x0Var = new x0(mVar, activity, (byte) 3);
                            uu0 uu0Var = vuVar.f0;
                            uu0Var.setText("");
                            uu0Var.setSelection(i4, uu0Var.getText().length());
                            uu0Var.setScrollX(i4);
                            vuVar.z0 = x0Var;
                            vuVar.k(true);
                            return;
                        }
                        return;
                    } else if (rxVar != null) {
                        g5b g5bVar = new g5b(activity);
                        g5bVar.a = 1;
                        g5bVar.s = -cm.M(32.0f);
                        mVar.d.v0(g5bVar);
                        return;
                    } else {
                        mVar.b.E0(0);
                        return;
                    }
                }
                return;
            case 18:
                dv dvVar = (dv) obj2;
                bu5 bu5Var = (bu5) obj;
                if (dvVar.h == 0) {
                    dvVar.a(1, true);
                    int i5 = ((o) bu5Var).b0;
                    TLRPC.Chat chat = bu5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ep7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new e(dvVar, i5, tL_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                z30 z30Var = (z30) obj2;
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
                if (currentTimeMillis - z30Var.I2 > 300) {
                    int i8 = ep7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    ep7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && z30Var.b != null) {
                        ?? qr5Var = new qr5(5, null, z30Var.getContext(), false);
                        z30Var.H2 = qr5Var;
                        qr5Var.setExtraTranslationY(cm.M(6.0f));
                        z30Var.H2.setText(on6.M0(2131744793, null));
                        z30Var.w1.addView(z30Var.H2, zdf.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        z30Var.H2.c(z30Var.N1);
                    }
                }
                z30Var.I2 = currentTimeMillis;
                return;
            case 20:
                ((y56) obj).v();
                ((z30) obj2).E0(6);
                return;
            case 21:
                wx6 wx6Var = (wx6) obj;
                z30 z30Var2 = (z30) ((q30) obj2).J;
                int i9 = z30Var2.a;
                LaunchActivity launchActivity = z30Var2.y2;
                ArrayList arrayList = (ArrayList) ep7.s1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(wx6Var.getText().toString())) {
                    String charSequence = wx6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof bp3) {
                        bp3 bp3Var = (bp3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) bp3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!bp3Var.q2 && (i2 > 10 || bp3Var.O)) {
                            if (!bp3Var.o2) {
                                bp3Var.y = 3;
                                bp3Var.b0.r.setText(charSequence);
                                bp3Var.b0.r.setSelection(charSequence.length());
                            } else {
                                bp3Var.b0.r.setText(charSequence);
                                bp3Var.b0.r.setSelection(charSequence.length());
                                io3 io3Var = bp3Var.G0;
                                if (io3Var != null && (N = io3Var.N(3)) >= 0 && bp3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    bp3Var.G0.getTabsView().f(N, N);
                                }
                            }
                            z30Var2.dismiss();
                            return;
                        }
                    }
                    bp3 bp3Var2 = new bp3(null);
                    bp3Var2.s2 = charSequence;
                    bp3Var2.y = 3;
                    launchActivity.u0(bp3Var2, false, false);
                    z30Var2.dismiss();
                    return;
                }
                return;
            case 22:
                id0 id0Var = (id0) obj2;
                ((boolean[]) obj)[0] = true;
                id0Var.M.G1(id0Var.h0);
                id0Var.U.dismiss();
                return;
            case 23:
                xd0 xd0Var = (xd0) obj2;
                xd0Var.b(false);
                xd0Var.e.i((yd0) obj);
                return;
            case 24:
                ((xu0) obj2).y0((Context) obj, view);
                return;
            case 25:
                ty0 ty0Var = (ty0) obj2;
                kr0 kr0Var = (kr0) obj;
                if (kr0Var.c()) {
                    kr0Var.a();
                } else {
                    File file = kr0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = kr0Var.d;
                        cm.v2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                    }
                }
                y56 y56Var = ty0Var.S0;
                if (y56Var != null) {
                    y56Var.v();
                    ty0Var.S0 = null;
                    return;
                }
                return;
            case 26:
                cm.g(((TL_account.TL_businessChatLink) obj2).link);
                d51.b0((zw1) obj).k(false).j();
                return;
            case 27:
                ((c91) ((a91) obj2).f).E0((gk2) obj);
                return;
            case 28:
                k91 k91Var = (k91) obj2;
                t91 t91Var = (t91) obj;
                p91 p91Var = k91Var.f.J;
                if (p91Var != null) {
                    p91Var.e(t91Var.c, t91Var.d, true);
                }
                o8 o8Var = k91Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            default:
                nb1 nb1Var = (nb1) obj2;
                kb1 kb1Var = (kb1) obj;
                ArrayList arrayList3 = kb1Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = nb1Var.getMessagesController().Y1(user.id);
                    nb1Var.O = user;
                    boolean z4 = kb1Var.e;
                    if (!z4 && (Y1 == null || !Y1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    u5d.m(user, z4, z2, nb1Var.getParentActivity(), null, nb1Var.getAccountInstance());
                    return;
                }
                boolean z5 = kb1Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) kb1Var.c.get(0)).id;
                ee eeVar5 = new ee(3, null, nb1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = nb1Var.getMessagesController().q4.G3.f();
                eeVar5.setOnCancelListener(new ta1(nb1Var, nb1Var.getConnectionsManager().sendRequest(getgroupcall, new sa1(nb1Var, eeVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                eeVar5.r(600L);
                return;
        }
    }
}
