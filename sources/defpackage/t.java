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
                new op8(42, (atb) obj, ((b1) obj2).getContext()).show();
                return;
            case 1:
                final s0 s0Var = (s0) obj2;
                final atb atbVar = (atb) obj;
                hv3 hv3Var = s0Var.S1;
                hv3 hv3Var2 = s0Var.R1;
                qh2 qh2Var = s0Var.U1;
                o51 o51Var = s0Var.X1;
                if (!o51Var.R) {
                    if (!o51Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            return;
                        }
                        return;
                    }
                    o51Var.setLoading(true);
                    if (s0Var.a2 != null) {
                        TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                        updatetone.flags |= 1;
                        updatetone.display_author = qh2Var.a.q;
                        updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                        updatetone.flags |= 2;
                        updatetone.emoji_id = s0Var.Y1.longValue();
                        updatetone.flags |= 4;
                        updatetone.title = hv3Var2.getText().toString();
                        updatetone.flags |= 8;
                        updatetone.prompt = hv3Var.getText().toString();
                        ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new hc((byte) 0), new ohc() {
                            @Override
                            public final void a(Object obj3, Object obj4) {
                                byte b2 = r3;
                                atb atbVar2 = atbVar;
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
                                            zo8.u(s0Var2.W1, atbVar2, tL_error, false);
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
                                                b1.m1(new p31(frameLayout, atbVar2), s0Var2.a);
                                                return;
                                            } else {
                                                zo8.u(frameLayout, atbVar2, tL_error, false);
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
                    createtone.display_author = qh2Var.a.q;
                    createtone.emoji_id = s0Var.Y1.longValue();
                    createtone.title = hv3Var2.getText().toString();
                    createtone.prompt = hv3Var.getText().toString();
                    ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new hc((byte) 0), new ohc() {
                        @Override
                        public final void a(Object obj3, Object obj4) {
                            byte b2 = r3;
                            atb atbVar2 = atbVar;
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
                                        zo8.u(s0Var2.W1, atbVar2, tL_error, false);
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
                                            b1.m1(new p31(frameLayout, atbVar2), s0Var2.a);
                                            return;
                                        } else {
                                            zo8.u(frameLayout, atbVar2, tL_error, false);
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
                ((vhc) obj2).a((TL_aicompose.AiComposeTone) obj);
                return;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = bh3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !rgc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == dgc.h(p5Var.a).e()) {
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
                    qj4 filter = q7Var.getFilter();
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
                eb ebVar = (eb) obj2;
                ebVar.b = true;
                ((dt) obj).run();
                ebVar.x.g3.O(true);
                return;
            case 7:
                ((bc) obj2).G0((Context) obj);
                return;
            case 8:
                hd hdVar = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar = hdVar.n0;
                    if (edVar != null) {
                        edVar.r(hdVar, -1);
                    }
                    if (hdVar.k0) {
                        hdVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                hd hdVar2 = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar2 = hdVar2.p0;
                    if (edVar2 != null) {
                        edVar2.r(hdVar2, -2);
                    }
                    if (hdVar2.k0) {
                        hdVar2.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                hd hdVar3 = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar3 = hdVar3.t0;
                    if (edVar3 != null) {
                        edVar3.r(hdVar3, -2);
                    }
                    if (hdVar3.k0) {
                        hdVar3.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                hd hdVar4 = (hd) obj2;
                if (!((zc) obj).a) {
                    qn9 qn9Var = hdVar4.r0;
                    if (qn9Var != null) {
                        qn9Var.r(hdVar4, -2);
                    }
                    if (hdVar4.k0) {
                        hdVar4.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((yx0) ((sed) obj2).a).w0.run();
                ((vhc) obj).a(null);
                return;
            case 13:
                r7 r7Var3 = (r7) obj2;
                fj fjVar = (fj) obj;
                r7Var3.U(null, null);
                r7Var3.O(fjVar.d, false);
                r7Var3.setupPopupRadialSelectors(fjVar.f);
                r7Var3.I(fjVar.e);
                return;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((j83) obj).onClick(null, intValue);
                return;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z3 = !zArr[0];
                zArr[0] = z3;
                ((vh2) view).c(z3, true);
                ((kg) obj).run();
                return;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((lx0) obj).run();
                return;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                rw rwVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (mVar.e()) {
                        if (mVar.getWebView() != null && !oVar.i0.a0) {
                            if (oVar.j0 != null) {
                                yv0 webView = mVar.getWebView();
                                if (webView != null) {
                                    str = webView.getTitle();
                                    str2 = webView.getUrl();
                                } else {
                                    str = null;
                                    str2 = null;
                                }
                                String r = cw0.r(str2);
                                eb ebVar2 = oVar.j0;
                                if (webView != null) {
                                    bitmap = webView.getFavicon();
                                } else {
                                    bitmap = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    str = ue6.M0(2131742471, null);
                                }
                                if (TextUtils.isEmpty(r)) {
                                    str3 = "about:blank";
                                } else {
                                    str3 = r;
                                }
                                dt dtVar = new dt(oVar, r, (byte) 0);
                                et etVar = new et(oVar, mVar, activity, (byte) 0);
                                ts tsVar = new ts(oVar, (byte) 1);
                                ts tsVar2 = new ts(oVar, (byte) 2);
                                c0 c0Var = new c0(oVar, r, mVar, (byte) 6);
                                va vaVar = ebVar2.x;
                                ImageView imageView = ebVar2.f;
                                if (bitmap == null) {
                                    imageView.setImageResource(2131232202);
                                    imageView.setColorFilter(new PorterDuffColorFilter(ebVar2.I, PorterDuff.Mode.SRC_IN));
                                    r8 = 0;
                                } else {
                                    imageView.setImageDrawable(new BitmapDrawable(ebVar2.getContext().getResources(), bitmap));
                                    r8 = 0;
                                    imageView.setColorFilter((ColorFilter) null);
                                }
                                TextView textView = ebVar2.r;
                                textView.setText(yw3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                                try {
                                    try {
                                        Uri parse = Uri.parse(str3);
                                        str3 = y01.x(parse, r8, r8, y01.a(parse.getHost()), r8);
                                    } catch (Exception e) {
                                        zd4.g(e, false);
                                    }
                                    str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                    str4 = str3;
                                }
                                TextView textView2 = ebVar2.s;
                                i4 = 0;
                                textView2.setText(yw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                                ebVar2.M = etVar;
                                ebVar2.N = tsVar;
                                ebVar2.O = tsVar2;
                                ebVar2.e.setOnClickListener(new t(ebVar2, dtVar, (byte) 6));
                                ebVar2.n.setOnClickListener(c0Var);
                                ebVar2.b = false;
                                ebVar2.setInput(null);
                                vaVar.g3.O(true);
                                vaVar.z0(0);
                            }
                            vt vtVar = oVar.i0;
                            y0 y0Var = new y0(mVar, activity, (byte) 2);
                            jt0 jt0Var = vtVar.c0;
                            jt0Var.setText("");
                            jt0Var.setSelection(i4, jt0Var.getText().length());
                            jt0Var.setScrollX(i4);
                            vtVar.w0 = y0Var;
                            vtVar.k(true);
                            return;
                        }
                        return;
                    } else if (rwVar != null) {
                        rsa rsaVar = new rsa(activity);
                        rsaVar.a = 1;
                        rsaVar.s = -gl.M(32.0f);
                        mVar.d.v0(rsaVar);
                        return;
                    } else {
                        mVar.b.C0(0);
                        return;
                    }
                }
                return;
            case 18:
                du duVar = (du) obj2;
                xl5 xl5Var = (xl5) obj;
                if (duVar.h == 0) {
                    duVar.a(1, true);
                    int i5 = ((o) xl5Var).Y;
                    TLRPC.Chat chat = xl5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = fg7.i1(chat);
                    ConnectionsManager.getInstance(i5).sendRequestTyped(tL_channels_joinChannel, new f(duVar, i5, tL_channels_joinChannel, chat, (byte) 2));
                    return;
                }
                return;
            case 19:
                s20 s20Var = (s20) obj2;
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
                if (currentTimeMillis - s20Var.F2 > 300) {
                    int i8 = fg7.f1().getInt("speedhint", 0) + 1;
                    if (i8 > 2) {
                        i8 = -10;
                    }
                    fg7.f1().edit().putInt("speedhint", i8).apply();
                    if (i8 >= 0 && s20Var.b != null) {
                        ?? lj5Var = new lj5(5, null, s20Var.getContext(), false);
                        s20Var.E2 = lj5Var;
                        lj5Var.setExtraTranslationY(gl.M(6.0f));
                        s20Var.E2.setText(ue6.M0(2131744913, null));
                        s20Var.t1.addView(s20Var.E2, vxe.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        s20Var.E2.c(s20Var.K1);
                    }
                }
                s20Var.F2 = currentTimeMillis;
                return;
            case 20:
                ((hx5) obj).v();
                ((s20) obj2).E0(6);
                return;
            case 21:
                mo6 mo6Var = (mo6) obj;
                s20 s20Var2 = (s20) ((j20) obj2).G;
                int i9 = s20Var2.a;
                LaunchActivity launchActivity = s20Var2.v2;
                ArrayList arrayList = (ArrayList) fg7.s1(i9).w.get(0);
                if (arrayList != null) {
                    i = arrayList.size();
                } else {
                    i = 0;
                }
                if (i > 10 && !TextUtils.isEmpty(mo6Var.getText().toString())) {
                    String charSequence = mo6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof yk3) {
                        yk3 yk3Var = (yk3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) yk3Var.getMessagesController().w.get(0);
                        if (arrayList2 != null) {
                            i2 = arrayList2.size();
                        } else {
                            i2 = 0;
                        }
                        if (!yk3Var.n2 && (i2 > 10 || yk3Var.L)) {
                            if (!yk3Var.l2) {
                                yk3Var.y = 3;
                                yk3Var.Y.r.setText(charSequence);
                                yk3Var.Y.r.setSelection(charSequence.length());
                            } else {
                                yk3Var.Y.r.setText(charSequence);
                                yk3Var.Y.r.setSelection(charSequence.length());
                                fk3 fk3Var = yk3Var.D0;
                                if (fk3Var != null && (N = fk3Var.N(3)) >= 0 && yk3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    yk3Var.D0.getTabsView().e(N, N);
                                }
                            }
                            s20Var2.dismiss();
                            return;
                        }
                    }
                    yk3 yk3Var2 = new yk3(null);
                    yk3Var2.p2 = charSequence;
                    yk3Var2.y = 3;
                    launchActivity.u0(yk3Var2, false, false);
                    s20Var2.dismiss();
                    return;
                }
                return;
            case 22:
                yb0 yb0Var = (yb0) obj2;
                ((boolean[]) obj)[0] = true;
                yb0Var.K.F1(yb0Var.Z);
                yb0Var.T.dismiss();
                return;
            case 23:
                nc0 nc0Var = (nc0) obj2;
                nc0Var.b(false);
                nc0Var.e.j((oc0) obj);
                return;
            case 24:
                ((mt0) obj2).r0((Context) obj, view);
                return;
            case 25:
                ix0 ix0Var = (ix0) obj2;
                wp0 wp0Var = (wp0) obj;
                if (wp0Var.c()) {
                    wp0Var.a();
                } else {
                    File file = wp0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = wp0Var.d;
                        gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                hx5 hx5Var = ix0Var.P0;
                if (hx5Var != null) {
                    hx5Var.v();
                    ix0Var.P0 = null;
                    return;
                }
                return;
            case 26:
                gl.g(((TL_account.TL_businessChatLink) obj2).link);
                p31.b0((ov1) obj).k(false).j();
                return;
            case 27:
                ((l71) ((j71) obj2).f).w0((vh2) obj);
                return;
            case 28:
                t71 t71Var = (t71) obj2;
                b81 b81Var = (b81) obj;
                x71 x71Var = t71Var.f.G;
                if (x71Var != null) {
                    x71Var.m(b81Var.c, b81Var.d, true);
                }
                m8 m8Var = t71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            default:
                w91 w91Var = (w91) obj2;
                t91 t91Var = (t91) obj;
                ArrayList arrayList3 = t91Var.b;
                if (arrayList3.size() == 1) {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = w91Var.getMessagesController().Y1(user.id);
                    w91Var.L = user;
                    boolean z4 = t91Var.e;
                    if (!z4 && (Y1 == null || !Y1.video_calls_available)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    gqc.m(user, z4, z2, w91Var.getParentActivity(), null, w91Var.getAccountInstance());
                    return;
                }
                boolean z5 = t91Var.e;
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) t91Var.c.get(0)).id;
                hd hdVar5 = new hd(3, null, w91Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = w91Var.getMessagesController().l4.F3.f();
                hdVar5.setOnCancelListener(new b91(w91Var, w91Var.getConnectionsManager().sendRequest(getgroupcall, new a91(w91Var, hdVar5, hashSet, tL_inputGroupCallInviteMessage, z5, (byte) 1)), (byte) 1));
                hdVar5.q(600L);
                return;
        }
    }
}
