package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class fw8 extends e6 {
    public final Context a;
    public final ProfileActivity b;

    public fw8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        TLRPC.EncryptedChat encryptedChat;
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        int i6;
        Integer num;
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        String str2;
        int i11;
        eka ekaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                dv8 dv8Var = profileActivity.R;
                if (dv8Var != null && (ekaVar = dv8Var.z0) != null && ekaVar.s0) {
                    profileActivity.c4();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.n3(false);
            } else if (i == 1) {
                s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                nu2 nu2Var = new nu2(bundle, profileActivity.D0);
                nu2Var.S = new zu8(profileActivity, b2);
                profileActivity.presentFragment(nu2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                    l.putString("selectAlertString", rf6.M0(2131745153, null));
                    l.putString("selectAlertStringGroup", rf6.M0(2131745154, null));
                    jl3 jl3Var = new jl3(l);
                    jl3Var.H2 = profileActivity;
                    profileActivity.presentFragment(jl3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.h1);
                    profileActivity.presentFragment(new nu2(bundle2, profileActivity.D0));
                } else if (i == 5) {
                    s8d b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b22 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M0 = rf6.M0(2131751475, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131754056, null);
                        alertDialog$Builder.j(rf6.M0(2131751521, null), new ga8(this, b22, (byte) 18));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        profileActivity.showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, profileActivity.D0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.h3(false);
                } else if (i == 45) {
                    profileActivity.h3(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new gq8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    wue wueVar = profileActivity.D0;
                    nv8 nv8Var = new nv8(this, (byte) 1);
                    Pattern pattern = sk.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        sy0 g = dd8.g(1, null, context, false);
                        fy0 fy0Var = g.z0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, g2i.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624193, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(pm.o());
                        textView2.setGravity(17);
                        textView2.setText(rf6.M0(2131751345, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = ave.A6;
                        bwe.X(textView2, i12, wueVar);
                        linearLayout.addView(textView2, g2i.t(-1, -2, 17, 20, 0, 20, 14));
                        hq8 hq8Var = new hq8(context, wueVar);
                        hq8Var.a.l(rf6.M0(2131751344, null), false);
                        hq8Var.b.setText(rf6.M0(2131751341, null));
                        hq8Var.d.setVisibility(8);
                        ImageView imageView2 = hq8Var.c;
                        imageView2.setImageResource(2131231860);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        bwe.s(imageView2, i12, wueVar, mode);
                        linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        hq8 hq8Var2 = new hq8(context, wueVar);
                        hq8Var2.a.l(rf6.M0(2131751343, null), false);
                        hq8Var2.b.setText(rf6.M0(2131751340, null));
                        hq8Var2.d.setVisibility(8);
                        ImageView imageView3 = hq8Var2.c;
                        imageView3.setImageResource(2131231892);
                        bwe.s(imageView3, i12, wueVar, mode);
                        linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        hq8 hq8Var3 = new hq8(context, wueVar);
                        hq8Var3.a.l(rf6.M0(2131751342, null), false);
                        hq8Var3.b.setText(rf6.M0(2131751339, null));
                        hq8Var3.d.setVisibility(8);
                        ImageView imageView4 = hq8Var3.c;
                        imageView4.setImageResource(2131231801);
                        bwe.s(imageView4, i12, wueVar, mode);
                        linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        k61 k61Var = new k61(wueVar, context, true);
                        k61Var.setOnClickListener(new s(zArr, fy0Var, (byte) 16));
                        k61Var.f();
                        k61Var.i(rf6.M0(2131751346, null), false, true);
                        linearLayout.addView(k61Var, g2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        g.Q = linearLayout;
                        g.show();
                        g.n(new cf2(zArr, nv8Var, (byte) 25));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new xo2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = rf6.J0(1, "DeleteTopics");
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    fyb g2 = gg7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                    if (g2 == null) {
                        str2 = "topic";
                    } else {
                        str2 = g2.title;
                    }
                    bfVar2.X = rf6.a0("DeleteSelectedTopic", null, 2131751421, str2);
                    alertDialog$Builder2.j(rf6.M0(2131751521, null), new te(this) {
                        public final fw8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void q(defpackage.bf r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.dw8.q(bf, int):void");
                        }
                    });
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), new h58((byte) 15));
                    bfVar2.show();
                    TextView textView3 = (TextView) bfVar2.d(-1);
                    if (textView3 != null) {
                        bwe.X(textView3, ave.k7, null);
                    }
                } else if (i == 24) {
                    bg9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.t1) {
                        profileActivity.presentFragment(y4f.m0(profileActivity.i1, profileActivity.j1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j2 = profileActivity.i1;
                    if (j2 != 0) {
                        bundle3.putLong("chat_id", j2);
                    } else if (profileActivity.v2) {
                        bundle3.putLong("user_id", profileActivity.h1);
                    }
                    u92 u92Var = new u92(bundle3);
                    lqb lqbVar = profileActivity.y2;
                    if (lqbVar != null) {
                        u92Var.x0(lqbVar);
                    } else {
                        u92Var.y0(profileActivity.z2);
                    }
                    profileActivity.presentFragment(u92Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    s8d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b23 != null) {
                        Bundle l2 = of4.l(2, "onlySelect", "dialogsType", true);
                        l2.putBoolean("resetDelegate", false);
                        l2.putBoolean("closeFragment", false);
                        jl3 jl3Var2 = new jl3(l2);
                        jl3Var2.H2 = new da8(this, b23, jl3Var2, (byte) 3);
                        profileActivity.presentFragment(jl3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.s3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.H2 != null) {
                            j = nth.E(encryptedChat.id);
                        } else {
                            j = profileActivity.h1;
                            if (j == 0) {
                                long j3 = profileActivity.i1;
                                if (j3 != 0) {
                                    j = -j3;
                                } else {
                                    return;
                                }
                            }
                        }
                        cw6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = cw6.X1;
                        mediaDataController.A0(j, 0, null);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else {
                    if (i != 15) {
                        if (i == 16) {
                            i2 = 16;
                        } else if (i == 17) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", profileActivity.i1);
                            bundle4.putInt("type", 2);
                            bundle4.putBoolean("open_search", true);
                            ig2 ig2Var = new ig2(bundle4);
                            ig2Var.J0(profileActivity.y2);
                            profileActivity.presentFragment(ig2Var);
                            return;
                        } else if (i == 18) {
                            profileActivity.v3();
                            return;
                        } else if (i == 19) {
                            profileActivity.presentFragment(t4b.l0(false, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))));
                            return;
                        } else if (i == 22) {
                            profileActivity.z3();
                            return;
                        } else if (i == 38) {
                            profileActivity.p3();
                            return;
                        } else if (i == 48) {
                            e3g e3gVar = new e3g(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                            e3gVar.j0 = true;
                            profileActivity.presentFragment(e3gVar);
                            return;
                        } else if (i == 39) {
                            Bundle h = dd8.h(2, "type");
                            h.putLong("dialog_id", -profileActivity.i1);
                            jq6 jq6Var = new jq6(h, null);
                            jq6Var.c = profileActivity.y2;
                            profileActivity.presentFragment(jq6Var);
                            return;
                        } else if (i == 20) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            String M02 = rf6.M0(2131754031, null);
                            bf bfVar3 = alertDialog$Builder3.a;
                            bfVar3.V = M02;
                            bfVar3.X = rf6.M0(2131754032, null);
                            alertDialog$Builder3.j(rf6.M0(2131744333, null), new te(this) {
                                public final fw8 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void q(defpackage.bf r13, int r14) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.dw8.q(bf, int):void");
                                }
                            });
                            alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                            profileActivity.showDialog(bfVar3);
                            return;
                        } else if (i == 44) {
                            i9 = ((e) profileActivity).currentAccount;
                            cv0.l(i9, profileActivity.h1);
                            return;
                        } else if (i == 21) {
                            if (profileActivity.getParentActivity() != null) {
                                if ((Build.VERSION.SDK_INT <= 28 || n21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                    return;
                                }
                                fc5 fc5Var = profileActivity.r0;
                                tq5 D = fc5Var.D(fc5Var.getRealPosition());
                                if (D != null) {
                                    if (D.p == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i8 = ((e) profileActivity).currentAccount;
                                    le4.I(i8);
                                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                    if (z) {
                                        str3 = "mp4";
                                    }
                                    File M = le4.M(tL_fileLocationToBeDeprecated2, str3, true, true);
                                    if (z && !M.exists()) {
                                        M = new File(le4.B(0), le4.t("mp4", D.f));
                                    }
                                    if (M.exists()) {
                                        MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va(this, z, (byte) 5));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 30) {
                            profileActivity.presentFragment(new UserInfoActivity());
                            return;
                        } else if (i == 40) {
                            w98 w98Var = new w98();
                            w98Var.L = profileActivity;
                            profileActivity.presentFragment(w98Var);
                            return;
                        } else if (i == 42) {
                            s8d b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (pm.g(profileActivity.getMessagesController().S2 + "/" + iif.p(b24))) {
                                j41.b0(profileActivity).k(false).j();
                                return;
                            }
                            return;
                        } else if (i == 43) {
                            profileActivity.presentFragment(new yf1(null));
                            return;
                        } else if (i == 31) {
                            profileActivity.presentFragment(new e(null));
                            return;
                        } else if (i == 33) {
                            int realPosition = profileActivity.r0.getRealPosition();
                            TLRPC.Photo F = profileActivity.r0.F(realPosition);
                            if (F != null) {
                                fc5 fc5Var2 = profileActivity.r0;
                                ArrayList arrayList = fc5Var2.f1;
                                ArrayList arrayList2 = fc5Var2.e1;
                                ArrayList arrayList3 = fc5Var2.d1;
                                ArrayList arrayList4 = fc5Var2.c1;
                                ArrayList arrayList5 = fc5Var2.a1;
                                ArrayList arrayList6 = fc5Var2.Y0;
                                ArrayList arrayList7 = fc5Var2.b1;
                                ArrayList arrayList8 = fc5Var2.Z0;
                                pf7 pf7Var = fc5Var2.W0;
                                if (pf7Var != null) {
                                    pf7Var.c(realPosition);
                                } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                    fc5Var2.g1++;
                                    arrayList8.remove(realPosition);
                                    arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                    arrayList6.remove(realPosition);
                                    arrayList6.add(0, (String) arrayList6.get(realPosition));
                                    ArrayList arrayList9 = fc5Var2.X0;
                                    arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                    arrayList5.remove(realPosition);
                                    arrayList5.add(0, (tq5) arrayList5.get(realPosition));
                                    arrayList7.remove(realPosition);
                                    arrayList7.add(0, (tq5) arrayList7.get(realPosition));
                                    arrayList4.remove(realPosition);
                                    arrayList4.add(0, (tq5) arrayList4.get(realPosition));
                                    arrayList3.remove(realPosition);
                                    arrayList3.add(0, (qkf) arrayList3.get(realPosition));
                                    arrayList2.remove(realPosition);
                                    arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                    arrayList.remove(realPosition);
                                    arrayList.add(0, (Float) arrayList.get(realPosition));
                                    fc5Var2.T0 = (tq5) arrayList7.get(0);
                                }
                                ?? tLMethod = new TLMethod();
                                x4c x4cVar = new x4c((byte) 0);
                                tLMethod.id = x4cVar;
                                x4cVar.id = F.id;
                                x4cVar.access_hash = F.access_hash;
                                x4cVar.file_reference = F.file_reference;
                                zhf userConfig = profileActivity.getUserConfig();
                                profileActivity.getConnectionsManager().sendRequest(tLMethod, new z78(this, userConfig, F, (byte) 8));
                                UndoView undoView = profileActivity.P;
                                long j4 = profileActivity.h1;
                                if (F.video_sizes.isEmpty()) {
                                    num = null;
                                } else {
                                    num = 1;
                                }
                                undoView.m(j4, num, 22);
                                s8d b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                                TLRPC.PhotoSize y = le4.y(F.sizes, 800, false, null, false);
                                if (b25 != null) {
                                    TLRPC.PhotoSize y2 = le4.y(F.sizes, 90, false, null, false);
                                    q9d q9dVar = b25.photo;
                                    q9dVar.photo_id = F.id;
                                    q9dVar.photo_small = y2.location;
                                    q9dVar.photo_big = y.location;
                                    userConfig.v(b25);
                                    userConfig.u(true);
                                    i7 = ((e) profileActivity).currentAccount;
                                    ws7.f(i7).k(ws7.l0, new Object[0]);
                                    profileActivity.B4(true);
                                }
                                fc5 fc5Var3 = profileActivity.r0;
                                fc5Var3.H0.g();
                                fc5Var3.L();
                                return;
                            }
                            return;
                        } else if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (gg7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                rzg.b(i6);
                                return;
                            }
                            int realPosition2 = profileActivity.r0.getRealPosition();
                            tq5 D2 = profileActivity.r0.D(realPosition2);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                le4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.m9;
                                File M2 = le4.M(D2.f, PhotoViewer.n0(D2), true, true);
                                if (D2.p == 2) {
                                    z2 = true;
                                }
                                if (z2) {
                                    tq5 G = profileActivity.r0.G(realPosition2);
                                    i5 = ((e) profileActivity).currentAccount;
                                    le4.I(i5);
                                    if (G == null) {
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        tL_fileLocationToBeDeprecated = G.f;
                                    }
                                    str = le4.M(tL_fileLocationToBeDeprecated, PhotoViewer.n0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(M2.getAbsolutePath(), str, z2);
                                return;
                            }
                            return;
                        } else if (i == 35) {
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            fc5 fc5Var4 = profileActivity.r0;
                            tq5 D3 = fc5Var4.D(fc5Var4.getRealPosition());
                            if (D3 != null) {
                                byte b = D3.p;
                                bf bfVar4 = alertDialog$Builder4.a;
                                if (b == 2) {
                                    r6 = 0;
                                    bfVar4.V = rf6.M0(2131754036, null);
                                    bfVar4.X = rf6.M0(2131754038, null);
                                } else {
                                    r6 = 0;
                                    bfVar4.V = rf6.M0(2131754047, null);
                                    bfVar4.X = rf6.M0(2131754049, null);
                                }
                                alertDialog$Builder4.j(rf6.M0(2131751521, r6), new te(this) {
                                    public final fw8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void q(defpackage.bf r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw8.q(bf, int):void");
                                    }
                                });
                                alertDialog$Builder4.g(rf6.M0(2131752532, r6), r6);
                                profileActivity.showDialog(bfVar4);
                                TextView textView4 = (TextView) bfVar4.d(-1);
                                if (textView4 != null) {
                                    bwe.X(textView4, ave.k7, profileActivity.D0);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 36) {
                            profileActivity.u3();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        i2 = 16;
                    }
                    if (i == i2) {
                        z2 = true;
                    }
                    profileActivity.o3(z2);
                }
            }
        }
    }
}
