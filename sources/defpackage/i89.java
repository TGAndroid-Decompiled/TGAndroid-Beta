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
public final class i89 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public i89(ProfileActivity profileActivity, Context context) {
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
        pza pzaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                a79 a79Var = profileActivity.R;
                if (a79Var != null && (pzaVar = a79Var.z0) != null && pzaVar.s0) {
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
                TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                ty2 ty2Var = new ty2(bundle, profileActivity.D0);
                ty2Var.S = new v69(profileActivity, b2);
                profileActivity.presentFragment(ty2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
                    k.putString("selectAlertString", qo6.M0(2131745186, null));
                    k.putString("selectAlertStringGroup", qo6.M0(2131745187, null));
                    zp3 zp3Var = new zp3(k);
                    zp3Var.H2 = profileActivity;
                    profileActivity.presentFragment(zp3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.h1);
                    profileActivity.presentFragment(new ty2(bundle2, profileActivity.D0));
                } else if (i == 5) {
                    TLRPC.User b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b22 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M0 = qo6.M0(2131751475, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131754056, null);
                        alertDialog$Builder.j(qo6.M0(2131751521, null), new il8(this, b22, (byte) 18));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        profileActivity.showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, profileActivity.D0);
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
                        new w19(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    krd krdVar = profileActivity.D0;
                    vp8 vp8Var = new vp8(this, (byte) 29);
                    Pattern pattern = dl.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        d01 h = de9.h(1, null, context, false);
                        qz0 qz0Var = h.z0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, tzg.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624193, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(an.o());
                        textView2.setGravity(17);
                        textView2.setText(qo6.M0(2131751345, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = ord.A6;
                        qsd.X(textView2, i12, krdVar);
                        linearLayout.addView(textView2, tzg.t(-1, -2, 17, 20, 0, 20, 14));
                        x19 x19Var = new x19(context, krdVar);
                        x19Var.a.l(qo6.M0(2131751344, null), false);
                        x19Var.b.setText(qo6.M0(2131751341, null));
                        x19Var.d.setVisibility(8);
                        ImageView imageView2 = x19Var.c;
                        imageView2.setImageResource(2131231860);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        qsd.s(imageView2, i12, krdVar, mode);
                        linearLayout.addView(x19Var, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        x19 x19Var2 = new x19(context, krdVar);
                        x19Var2.a.l(qo6.M0(2131751343, null), false);
                        x19Var2.b.setText(qo6.M0(2131751340, null));
                        x19Var2.d.setVisibility(8);
                        ImageView imageView3 = x19Var2.c;
                        imageView3.setImageResource(2131231892);
                        qsd.s(imageView3, i12, krdVar, mode);
                        linearLayout.addView(x19Var2, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        x19 x19Var3 = new x19(context, krdVar);
                        x19Var3.a.l(qo6.M0(2131751342, null), false);
                        x19Var3.b.setText(qo6.M0(2131751339, null));
                        x19Var3.d.setVisibility(8);
                        ImageView imageView4 = x19Var3.c;
                        imageView4.setImageResource(2131231801);
                        qsd.s(imageView4, i12, krdVar, mode);
                        linearLayout.addView(x19Var3, tzg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        z71 z71Var = new z71(krdVar, context, true);
                        z71Var.setOnClickListener(new s(zArr, qz0Var, (byte) 16));
                        z71Var.f();
                        z71Var.i(qo6.M0(2131751346, null), false, true);
                        linearLayout.addView(z71Var, tzg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.Q = linearLayout;
                        h.show();
                        h.m(new aj2(zArr, vp8Var, (byte) 25));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().y5(profileActivity.h1, 0, false, new at2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = qo6.J0(1, "DeleteTopics");
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic g = kq7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                    if (g == null) {
                        str2 = "topic";
                    } else {
                        str2 = g.title;
                    }
                    dfVar2.X = qo6.a0("DeleteSelectedTopic", null, 2131751421, str2);
                    alertDialog$Builder2.j(qo6.M0(2131751521, null), new ve(this) {
                        public final i89 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void o(defpackage.df r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.g89.o(df, int):void");
                        }
                    });
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), new lf8((byte) 16));
                    dfVar2.show();
                    TextView textView3 = (TextView) dfVar2.d(-1);
                    if (textView3 != null) {
                        qsd.X(textView3, ord.k7, null);
                    }
                } else if (i == 24) {
                    zs9.B0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.t1) {
                        profileActivity.presentFragment(a2e.n0(profileActivity.i1, profileActivity.j1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j2 = profileActivity.i1;
                    if (j2 != 0) {
                        bundle3.putLong("chat_id", j2);
                    } else if (profileActivity.v2) {
                        bundle3.putLong("user_id", profileActivity.h1);
                    }
                    cd2 cd2Var = new cd2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.y2;
                    if (chatFull != null) {
                        cd2Var.y0(chatFull);
                    } else {
                        cd2Var.z0(profileActivity.z2);
                    }
                    profileActivity.presentFragment(cd2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b23 != null) {
                        Bundle k2 = kl4.k(2, "onlySelect", "dialogsType", true);
                        k2.putBoolean("resetDelegate", false);
                        k2.putBoolean("closeFragment", false);
                        zp3 zp3Var2 = new zp3(k2);
                        zp3Var2.H2 = new fl8(this, b23, zp3Var2, (byte) 3);
                        profileActivity.presentFragment(zp3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.s3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.H2 != null) {
                            j = dm3.E(encryptedChat.id);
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
                        q57 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = q57.X1;
                        mediaDataController.A0(j, 0, null);
                    } catch (Exception e) {
                        mk4.g(e, true);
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
                            hk2 hk2Var = new hk2(bundle4);
                            hk2Var.J0(profileActivity.y2);
                            profileActivity.presentFragment(hk2Var);
                            return;
                        } else if (i == 18) {
                            profileActivity.v3();
                            return;
                        } else if (i == 19) {
                            profileActivity.presentFragment(elb.m0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
                            return;
                        } else if (i == 22) {
                            profileActivity.z3();
                            return;
                        } else if (i == 38) {
                            profileActivity.p3();
                            return;
                        } else if (i == 48) {
                            c1f c1fVar = new c1f(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                            c1fVar.j0 = true;
                            profileActivity.presentFragment(c1fVar);
                            return;
                        } else if (i == 39) {
                            Bundle i13 = de9.i(2, "type");
                            i13.putLong("dialog_id", -profileActivity.i1);
                            xz6 xz6Var = new xz6(i13, null);
                            xz6Var.c = profileActivity.y2;
                            profileActivity.presentFragment(xz6Var);
                            return;
                        } else if (i == 20) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            String M02 = qo6.M0(2131754031, null);
                            df dfVar3 = alertDialog$Builder3.a;
                            dfVar3.V = M02;
                            dfVar3.X = qo6.M0(2131754032, null);
                            alertDialog$Builder3.j(qo6.M0(2131744368, null), new ve(this) {
                                public final i89 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void o(defpackage.df r13, int r14) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.g89.o(df, int):void");
                                }
                            });
                            alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                            profileActivity.showDialog(dfVar3);
                            return;
                        } else if (i == 44) {
                            i9 = ((e) profileActivity).currentAccount;
                            nw0.l(i9, profileActivity.h1);
                            return;
                        } else if (i == 21) {
                            if (profileActivity.getParentActivity() != null) {
                                if ((Build.VERSION.SDK_INT <= 28 || a41.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                    return;
                                }
                                o79 o79Var = profileActivity.r0;
                                oz5 D = o79Var.D(o79Var.getRealPosition());
                                if (D != null) {
                                    if (D.p == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i8 = ((e) profileActivity).currentAccount;
                                    hk4.I(i8);
                                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                    if (z) {
                                        str3 = "mp4";
                                    }
                                    File M = hk4.M(tL_fileLocationToBeDeprecated2, str3, true, true);
                                    if (z && !M.exists()) {
                                        M = new File(hk4.B(0), hk4.t("mp4", D.f));
                                    }
                                    if (M.exists()) {
                                        MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                            yk8 yk8Var = new yk8();
                            yk8Var.L = profileActivity;
                            profileActivity.presentFragment(yk8Var);
                            return;
                        } else if (i == 42) {
                            TLRPC.User b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (an.g(profileActivity.getMessagesController().S2 + "/" + zfe.p(b24))) {
                                x51.b0(profileActivity).k(false).j();
                                return;
                            }
                            return;
                        } else if (i == 43) {
                            profileActivity.presentFragment(new uh1(null));
                            return;
                        } else if (i == 31) {
                            profileActivity.presentFragment(new e(null));
                            return;
                        } else if (i == 33) {
                            int realPosition = profileActivity.r0.getRealPosition();
                            TLRPC.Photo F = profileActivity.r0.F(realPosition);
                            if (F != null) {
                                o79 o79Var2 = profileActivity.r0;
                                ArrayList arrayList = o79Var2.f1;
                                ArrayList arrayList2 = o79Var2.e1;
                                ArrayList arrayList3 = o79Var2.d1;
                                ArrayList arrayList4 = o79Var2.c1;
                                ArrayList arrayList5 = o79Var2.a1;
                                ArrayList arrayList6 = o79Var2.Y0;
                                ArrayList arrayList7 = o79Var2.b1;
                                ArrayList arrayList8 = o79Var2.Z0;
                                tp7 tp7Var = o79Var2.W0;
                                if (tp7Var != null) {
                                    tp7Var.c(realPosition);
                                } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                    o79Var2.g1++;
                                    arrayList8.remove(realPosition);
                                    arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                    arrayList6.remove(realPosition);
                                    arrayList6.add(0, (String) arrayList6.get(realPosition));
                                    ArrayList arrayList9 = o79Var2.X0;
                                    arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                    arrayList5.remove(realPosition);
                                    arrayList5.add(0, (oz5) arrayList5.get(realPosition));
                                    arrayList7.remove(realPosition);
                                    arrayList7.add(0, (oz5) arrayList7.get(realPosition));
                                    arrayList4.remove(realPosition);
                                    arrayList4.add(0, (oz5) arrayList4.get(realPosition));
                                    arrayList3.remove(realPosition);
                                    arrayList3.add(0, (jie) arrayList3.get(realPosition));
                                    arrayList2.remove(realPosition);
                                    arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                    arrayList.remove(realPosition);
                                    arrayList.add(0, (Float) arrayList.get(realPosition));
                                    o79Var2.T0 = (oz5) arrayList7.get(0);
                                }
                                ?? tLMethod = new TLMethod();
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tLMethod.id = tL_inputPhoto;
                                tL_inputPhoto.id = F.id;
                                tL_inputPhoto.access_hash = F.access_hash;
                                tL_inputPhoto.file_reference = F.file_reference;
                                mfe userConfig = profileActivity.getUserConfig();
                                profileActivity.getConnectionsManager().sendRequest(tLMethod, new ui8(this, userConfig, F, (byte) 8));
                                UndoView undoView = profileActivity.P;
                                long j4 = profileActivity.h1;
                                if (F.video_sizes.isEmpty()) {
                                    num = null;
                                } else {
                                    num = 1;
                                }
                                undoView.m(j4, num, 22);
                                TLRPC.User b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                                TLRPC.PhotoSize y = hk4.y(F.sizes, 800, false, null, false);
                                if (b25 != null) {
                                    TLRPC.PhotoSize y2 = hk4.y(F.sizes, 90, false, null, false);
                                    TLRPC.UserProfilePhoto userProfilePhoto = b25.photo;
                                    userProfilePhoto.photo_id = F.id;
                                    userProfilePhoto.photo_small = y2.location;
                                    userProfilePhoto.photo_big = y.location;
                                    userConfig.v(b25);
                                    userConfig.u(true);
                                    i7 = ((e) profileActivity).currentAccount;
                                    e38.f(i7).k(e38.l0, new Object[0]);
                                    profileActivity.B4(true);
                                }
                                o79 o79Var3 = profileActivity.r0;
                                o79Var3.H0.g();
                                o79Var3.L();
                                return;
                            }
                            return;
                        } else if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (kq7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition2 = profileActivity.r0.getRealPosition();
                            oz5 D2 = profileActivity.r0.D(realPosition2);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                hk4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File M2 = hk4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                if (D2.p == 2) {
                                    z2 = true;
                                }
                                if (z2) {
                                    oz5 G = profileActivity.r0.G(realPosition2);
                                    i5 = ((e) profileActivity).currentAccount;
                                    hk4.I(i5);
                                    if (G == null) {
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        tL_fileLocationToBeDeprecated = G.f;
                                    }
                                    str = hk4.M(tL_fileLocationToBeDeprecated, PhotoViewer.p0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(M2.getAbsolutePath(), str, z2);
                                return;
                            }
                            return;
                        } else if (i == 35) {
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            o79 o79Var4 = profileActivity.r0;
                            oz5 D3 = o79Var4.D(o79Var4.getRealPosition());
                            if (D3 != null) {
                                byte b = D3.p;
                                df dfVar4 = alertDialog$Builder4.a;
                                if (b == 2) {
                                    r6 = 0;
                                    dfVar4.V = qo6.M0(2131754036, null);
                                    dfVar4.X = qo6.M0(2131754038, null);
                                } else {
                                    r6 = 0;
                                    dfVar4.V = qo6.M0(2131754047, null);
                                    dfVar4.X = qo6.M0(2131754049, null);
                                }
                                alertDialog$Builder4.j(qo6.M0(2131751521, r6), new ve(this) {
                                    public final i89 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void o(defpackage.df r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.g89.o(df, int):void");
                                    }
                                });
                                alertDialog$Builder4.g(qo6.M0(2131752532, r6), r6);
                                profileActivity.showDialog(dfVar4);
                                TextView textView4 = (TextView) dfVar4.d(-1);
                                if (textView4 != null) {
                                    qsd.X(textView4, ord.k7, profileActivity.D0);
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
