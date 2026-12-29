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
public final class h19 extends c6 {
    public final Context a;
    public final ProfileActivity b;

    public h19(ProfileActivity profileActivity, Context context) {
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
        sqa sqaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                e09 e09Var = profileActivity.R;
                if (e09Var != null && (sqaVar = e09Var.z0) != null && sqaVar.s0) {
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
                k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                cw2 cw2Var = new cw2(bundle, profileActivity.D0);
                cw2Var.S = new zz8(profileActivity, b2);
                profileActivity.presentFragment(cw2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                    k.putString("selectAlertString", fj6.M0(2131745153, null));
                    k.putString("selectAlertStringGroup", fj6.M0(2131745154, null));
                    an3 an3Var = new an3(k);
                    an3Var.H2 = profileActivity;
                    profileActivity.presentFragment(an3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.h1);
                    profileActivity.presentFragment(new cw2(bundle2, profileActivity.D0));
                } else if (i == 5) {
                    k2d b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b22 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M0 = fj6.M0(2131751475, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131754056, null);
                        alertDialog$Builder.j(fj6.M0(2131751521, null), new ve8(this, b22, (byte) 19));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        profileActivity.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, profileActivity.D0);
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
                        new dv8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    ule uleVar = profileActivity.D0;
                    gz8 gz8Var = new gz8(this, (byte) 4);
                    Pattern pattern = qk.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        dz0 h = y69.h(1, null, context, false);
                        qy0 qy0Var = h.z0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, euh.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624193, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(nm.o());
                        textView2.setGravity(17);
                        textView2.setText(fj6.M0(2131751345, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = yle.A6;
                        ane.X(textView2, i12, uleVar);
                        linearLayout.addView(textView2, euh.t(-1, -2, 17, 20, 0, 20, 14));
                        ev8 ev8Var = new ev8(context, uleVar);
                        ev8Var.a.l(fj6.M0(2131751344, null), false);
                        ev8Var.b.setText(fj6.M0(2131751341, null));
                        ev8Var.d.setVisibility(8);
                        ImageView imageView2 = ev8Var.c;
                        imageView2.setImageResource(2131231860);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        ane.s(imageView2, i12, uleVar, mode);
                        linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        ev8 ev8Var2 = new ev8(context, uleVar);
                        ev8Var2.a.l(fj6.M0(2131751343, null), false);
                        ev8Var2.b.setText(fj6.M0(2131751340, null));
                        ev8Var2.d.setVisibility(8);
                        ImageView imageView3 = ev8Var2.c;
                        imageView3.setImageResource(2131231892);
                        ane.s(imageView3, i12, uleVar, mode);
                        linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        ev8 ev8Var3 = new ev8(context, uleVar);
                        ev8Var3.a.l(fj6.M0(2131751342, null), false);
                        ev8Var3.b.setText(fj6.M0(2131751339, null));
                        ev8Var3.d.setVisibility(8);
                        ImageView imageView4 = ev8Var3.c;
                        imageView4.setImageResource(2131231801);
                        ane.s(imageView4, i12, uleVar, mode);
                        linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        w61 w61Var = new w61(uleVar, context, true);
                        w61Var.setOnClickListener(new s(zArr, qy0Var, (byte) 16));
                        w61Var.f();
                        w61Var.i(fj6.M0(2131751346, null), false, true);
                        linearLayout.addView(w61Var, euh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.Q = linearLayout;
                        h.show();
                        h.m(new pg2(zArr, gz8Var, (byte) 25));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new mq2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = fj6.J0(1, "DeleteTopics");
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic g = mk7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                    if (g == null) {
                        str2 = "topic";
                    } else {
                        str2 = g.title;
                    }
                    zeVar2.X = fj6.a0("DeleteSelectedTopic", null, 2131751421, str2);
                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new re(this) {
                        public final h19 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void u(defpackage.ze r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.f19.u(ze, int):void");
                        }
                    });
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), new s98((byte) 15));
                    zeVar2.show();
                    TextView textView3 = (TextView) zeVar2.d(-1);
                    if (textView3 != null) {
                        ane.X(textView3, yle.k7, null);
                    }
                } else if (i == 24) {
                    ml9.B0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.t1) {
                        profileActivity.presentFragment(cwe.n0(profileActivity.i1, profileActivity.j1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j2 = profileActivity.i1;
                    if (j2 != 0) {
                        bundle3.putLong("chat_id", j2);
                    } else if (profileActivity.v2) {
                        bundle3.putLong("user_id", profileActivity.h1);
                    }
                    bb2 bb2Var = new bb2(bundle3);
                    dxb dxbVar = profileActivity.y2;
                    if (dxbVar != null) {
                        bb2Var.y0(dxbVar);
                    } else {
                        bb2Var.z0(profileActivity.z2);
                    }
                    profileActivity.presentFragment(bb2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    k2d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                    if (b23 != null) {
                        Bundle k2 = sh4.k(2, "onlySelect", "dialogsType", true);
                        k2.putBoolean("resetDelegate", false);
                        k2.putBoolean("closeFragment", false);
                        an3 an3Var2 = new an3(k2);
                        an3Var2.H2 = new ue8(this, b23, an3Var2, (byte) 3);
                        profileActivity.presentFragment(an3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.s3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.H2 != null) {
                            j = gj3.E(encryptedChat.id);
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
                        zz6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = zz6.X1;
                        mediaDataController.A0(j, 0, null);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                } else {
                    if (i != 15) {
                        i2 = 16;
                        if (i != 16) {
                            if (i == 17) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", profileActivity.i1);
                                bundle4.putInt("type", 2);
                                bundle4.putBoolean("open_search", true);
                                vh2 vh2Var = new vh2(bundle4);
                                vh2Var.J0(profileActivity.y2);
                                profileActivity.presentFragment(vh2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.v3();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(sbb.m0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.z3();
                                return;
                            } else if (i == 38) {
                                profileActivity.p3();
                                return;
                            } else if (i == 48) {
                                gvf gvfVar = new gvf(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                                gvfVar.j0 = true;
                                profileActivity.presentFragment(gvfVar);
                                return;
                            } else if (i == 39) {
                                Bundle i13 = y69.i(2, "type");
                                i13.putLong("dialog_id", -profileActivity.i1);
                                gu6 gu6Var = new gu6(i13, null);
                                gu6Var.c = profileActivity.y2;
                                profileActivity.presentFragment(gu6Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                                String M02 = fj6.M0(2131754031, null);
                                ze zeVar3 = alertDialog$Builder3.a;
                                zeVar3.V = M02;
                                zeVar3.X = fj6.M0(2131754032, null);
                                alertDialog$Builder3.j(fj6.M0(2131744335, null), new re(this) {
                                    public final h19 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void u(defpackage.ze r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.f19.u(ze, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                                profileActivity.showDialog(zeVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                nv0.l(i9, profileActivity.h1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || z21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    af5 af5Var = profileActivity.r0;
                                    au5 D = af5Var.D(af5Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        pg4.I(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File M = pg4.M(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !M.exists()) {
                                            M = new File(pg4.B(0), pg4.t("mp4", D.f));
                                        }
                                        if (M.exists()) {
                                            MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new ta(this, z, (byte) 5));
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
                                ne8 ne8Var = new ne8();
                                ne8Var.L = profileActivity;
                                profileActivity.presentFragment(ne8Var);
                                return;
                            } else if (i == 42) {
                                k2d b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                                if (nm.g(profileActivity.getMessagesController().S2 + "/" + faf.p(b24))) {
                                    v41.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new ng1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity.r0.F(realPosition);
                                if (F != null) {
                                    af5 af5Var2 = profileActivity.r0;
                                    ArrayList arrayList = af5Var2.f1;
                                    ArrayList arrayList2 = af5Var2.e1;
                                    ArrayList arrayList3 = af5Var2.d1;
                                    ArrayList arrayList4 = af5Var2.c1;
                                    ArrayList arrayList5 = af5Var2.a1;
                                    ArrayList arrayList6 = af5Var2.Y0;
                                    ArrayList arrayList7 = af5Var2.b1;
                                    ArrayList arrayList8 = af5Var2.Z0;
                                    vj7 vj7Var = af5Var2.W0;
                                    if (vj7Var != null) {
                                        vj7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        af5Var2.g1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = af5Var2.X0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (au5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (au5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (au5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (ncf) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        af5Var2.T0 = (au5) arrayList7.get(0);
                                    }
                                    ?? tLMethod = new TLMethod();
                                    w8c w8cVar = new w8c((byte) 0);
                                    tLMethod.id = w8cVar;
                                    w8cVar.id = F.id;
                                    w8cVar.access_hash = F.access_hash;
                                    w8cVar.file_reference = F.file_reference;
                                    t9f userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tLMethod, new pc8(this, userConfig, F, (byte) 8));
                                    UndoView undoView = profileActivity.P;
                                    long j4 = profileActivity.h1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j4, num, 22);
                                    k2d b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize y = pg4.y(F.sizes, 800, false, null, false);
                                    if (b25 != null) {
                                        TLRPC.PhotoSize y2 = pg4.y(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = b25.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = y2.location;
                                        userProfilePhoto.photo_big = y.location;
                                        userConfig.v(b25);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        ex7.f(i7).k(ex7.l0, new Object[0]);
                                        profileActivity.B4(true);
                                    }
                                    af5 af5Var3 = profileActivity.r0;
                                    af5Var3.H0.g();
                                    af5Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (mk7.w1(i3).B2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    csg.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.r0.getRealPosition();
                                au5 D2 = profileActivity.r0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    pg4.I(i4);
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    File M2 = pg4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        au5 G = profileActivity.r0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        pg4.I(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = pg4.M(tL_fileLocationToBeDeprecated, PhotoViewer.p0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.u0.p(M2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                                af5 af5Var4 = profileActivity.r0;
                                au5 D3 = af5Var4.D(af5Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    ze zeVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        zeVar4.V = fj6.M0(2131754036, null);
                                        zeVar4.X = fj6.M0(2131754038, null);
                                    } else {
                                        r6 = 0;
                                        zeVar4.V = fj6.M0(2131754047, null);
                                        zeVar4.X = fj6.M0(2131754049, null);
                                    }
                                    alertDialog$Builder4.j(fj6.M0(2131751521, r6), new re(this) {
                                        public final h19 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void u(defpackage.ze r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.f19.u(ze, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(fj6.M0(2131752532, r6), r6);
                                    profileActivity.showDialog(zeVar4);
                                    TextView textView4 = (TextView) zeVar4.d(-1);
                                    if (textView4 != null) {
                                        ane.X(textView4, yle.k7, profileActivity.D0);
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
