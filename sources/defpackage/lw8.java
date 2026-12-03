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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class lw8 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public lw8(ProfileActivity profileActivity, Context context) {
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
        pma pmaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                pw8 pw8Var = profileActivity.O;
                if (pw8Var != null && (pmaVar = pw8Var.L0) != null && pmaVar.o0) {
                    profileActivity.F3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.R2(false);
            } else if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                yv2 yv2Var = new yv2(bundle, profileActivity.A0);
                yv2Var.P = new ev8(profileActivity, X1);
                profileActivity.presentFragment(yv2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = ig4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", of6.M0(2131745345, null));
                    j2.putString("selectAlertStringGroup", of6.M0(2131745346, null));
                    rl3 rl3Var = new rl3(j2);
                    rl3Var.E2 = profileActivity;
                    profileActivity.presentFragment(rl3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new yv2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = of6.M0(2131751509, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = of6.M0(2131754088, null);
                        alertDialog$Builder.j(of6.M0(2131751555, null), new ld8(this, X12, (byte) 13));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        profileActivity.showDialog(pdVar);
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.L2(false);
                } else if (i == 45) {
                    profileActivity.L2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new cq8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    rtb rtbVar = profileActivity.A0;
                    qj8 qj8Var = new qj8(this, (byte) 12);
                    Pattern pattern = qj.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        ky0 h = cn9.h(1, null, context, false);
                        xx0 xx0Var = h.w0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, sye.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624175, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(ol.o());
                        textView2.setGravity(17);
                        textView2.setText(of6.M0(2131751379, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = wtb.G6;
                        uub.X(textView2, i12, rtbVar);
                        linearLayout.addView(textView2, sye.t(-1, -2, 17, 20, 0, 20, 14));
                        dq8 dq8Var = new dq8(context, rtbVar);
                        dq8Var.a.l(of6.M0(2131751378, null), false);
                        dq8Var.b.setText(of6.M0(2131751375, null));
                        dq8Var.d.setVisibility(8);
                        ImageView imageView2 = dq8Var.c;
                        imageView2.setImageResource(2131231854);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        uub.s(imageView2, i12, rtbVar, mode);
                        linearLayout.addView(dq8Var, sye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        dq8 dq8Var2 = new dq8(context, rtbVar);
                        dq8Var2.a.l(of6.M0(2131751377, null), false);
                        dq8Var2.b.setText(of6.M0(2131751374, null));
                        dq8Var2.d.setVisibility(8);
                        ImageView imageView3 = dq8Var2.c;
                        imageView3.setImageResource(2131231886);
                        uub.s(imageView3, i12, rtbVar, mode);
                        linearLayout.addView(dq8Var2, sye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        dq8 dq8Var3 = new dq8(context, rtbVar);
                        dq8Var3.a.l(of6.M0(2131751376, null), false);
                        dq8Var3.b.setText(of6.M0(2131751373, null));
                        dq8Var3.d.setVisibility(8);
                        ImageView imageView4 = dq8Var3.c;
                        imageView4.setImageResource(2131231795);
                        uub.s(imageView4, i12, rtbVar, mode);
                        linearLayout.addView(dq8Var3, sye.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        a61 a61Var = new a61(rtbVar, context, true);
                        a61Var.setOnClickListener(new t(zArr, xx0Var, (byte) 16));
                        a61Var.f();
                        a61Var.i(of6.M0(2131751380, null), false, true);
                        linearLayout.addView(a61Var, sye.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.N = linearLayout;
                        h.show();
                        h.n(new lg2(zArr, qj8Var, (byte) 23));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().q5(profileActivity.e1, 0, false, new eq2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = of6.J0(1, "DeleteTopics");
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = yg7.s1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    pdVar2.U = of6.a0("DeleteSelectedTopic", null, 2131751455, str2);
                    alertDialog$Builder2.j(of6.M0(2131751555, null), new md(this) {
                        public final lw8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void n(defpackage.pd r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jw8.n(pd, int):void");
                        }
                    });
                    alertDialog$Builder2.g(of6.M0(2131752562, null), new yf8((byte) 5));
                    pdVar2.show();
                    TextView textView3 = (TextView) pdVar2.c(-1);
                    if (textView3 != null) {
                        uub.X(textView3, wtb.q7, null);
                    }
                } else if (i == 24) {
                    xg9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(v3c.f0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    ua2 ua2Var = new ua2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        ua2Var.q0(chatFull);
                    } else {
                        ua2Var.r0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(ua2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X13 != null) {
                        Bundle j4 = ig4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        rl3 rl3Var2 = new rl3(j4);
                        rl3Var2.E2 = new n98(this, X13, rl3Var2, (byte) 3);
                        profileActivity.presentFragment(rl3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.W2();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = uh3.E(encryptedChat.id);
                        } else {
                            j = profileActivity.e1;
                            if (j == 0) {
                                long j5 = profileActivity.f1;
                                if (j5 != 0) {
                                    j = -j5;
                                } else {
                                    return;
                                }
                            }
                        }
                        gw6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = gw6.U1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                } else {
                    if (i != 15) {
                        i2 = 16;
                        if (i != 16) {
                            if (i == 17) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", profileActivity.f1);
                                bundle4.putInt("type", 2);
                                bundle4.putBoolean("open_search", true);
                                rh2 rh2Var = new rh2(bundle4);
                                rh2Var.B0(profileActivity.v2);
                                profileActivity.presentFragment(rh2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.Z2();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(o7b.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.c3();
                                return;
                            } else if (i == 38) {
                                profileActivity.T2();
                                return;
                            } else if (i == 48) {
                                j0d j0dVar = new j0d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                                j0dVar.g0 = true;
                                profileActivity.presentFragment(j0dVar);
                                return;
                            } else if (i == 39) {
                                Bundle j6 = my6.j(2, "type");
                                j6.putLong("dialog_id", -profileActivity.f1);
                                cq6 cq6Var = new cq6(j6, null);
                                cq6Var.c = profileActivity.v2;
                                profileActivity.presentFragment(cq6Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                String M02 = of6.M0(2131754063, null);
                                pd pdVar3 = alertDialog$Builder3.a;
                                pdVar3.S = M02;
                                pdVar3.U = of6.M0(2131754064, null);
                                alertDialog$Builder3.j(of6.M0(2131744558, null), new md(this) {
                                    public final lw8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void n(defpackage.pd r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw8.n(pd, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(of6.M0(2131752562, null), null);
                                profileActivity.showDialog(pdVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                uu0.l(i9, profileActivity.e1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || d21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    rv8 rv8Var = profileActivity.o0;
                                    cr5 D = rv8Var.D(rv8Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        pe4.H(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File L = pe4.L(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !L.exists()) {
                                            L = new File(pe4.A(0), pe4.s("mp4", D.f));
                                        }
                                        if (L.exists()) {
                                            MediaController.f0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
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
                                g98 g98Var = new g98();
                                g98Var.I = profileActivity;
                                profileActivity.presentFragment(g98Var);
                                return;
                            } else if (i == 42) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (ol.g(profileActivity.getMessagesController().N2 + "/" + lhc.p(X14))) {
                                    b41.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new wf1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity.o0.F(realPosition);
                                if (F != null) {
                                    rv8 rv8Var2 = profileActivity.o0;
                                    ArrayList arrayList = rv8Var2.c1;
                                    ArrayList arrayList2 = rv8Var2.b1;
                                    ArrayList arrayList3 = rv8Var2.a1;
                                    ArrayList arrayList4 = rv8Var2.Z0;
                                    ArrayList arrayList5 = rv8Var2.X0;
                                    ArrayList arrayList6 = rv8Var2.V0;
                                    ArrayList arrayList7 = rv8Var2.Y0;
                                    ArrayList arrayList8 = rv8Var2.W0;
                                    hg7 hg7Var = rv8Var2.T0;
                                    if (hg7Var != null) {
                                        hg7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        rv8Var2.d1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = rv8Var2.U0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (cr5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (cr5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (cr5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (ijc) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        rv8Var2.Q0 = (cr5) arrayList7.get(0);
                                    }
                                    TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = F.id;
                                    tL_inputPhoto.access_hash = F.access_hash;
                                    tL_inputPhoto.file_reference = F.file_reference;
                                    xgc userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ss8(this, userConfig, F, (byte) 5));
                                    UndoView undoView = profileActivity.M;
                                    long j7 = profileActivity.e1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j7, num, 22);
                                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize x = pe4.x(F.sizes, 800, false, null, false);
                                    if (X15 != null) {
                                        TLRPC.PhotoSize x2 = pe4.x(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = X15.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = x2.location;
                                        userProfilePhoto.photo_big = x.location;
                                        userConfig.v(X15);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        ds7.f(i7).k(ds7.j0, new Object[0]);
                                        profileActivity.e4(true);
                                    }
                                    rv8 rv8Var3 = profileActivity.o0;
                                    rv8Var3.E0.g();
                                    rv8Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (yg7.s1(i3).w2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    i5.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.o0.getRealPosition();
                                cr5 D2 = profileActivity.o0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    pe4.H(i4);
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    File L2 = pe4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        cr5 G = profileActivity.o0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        pe4.H(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = pe4.L(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.r0.p(L2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                rv8 rv8Var4 = profileActivity.o0;
                                cr5 D3 = rv8Var4.D(rv8Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    pd pdVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        pdVar4.S = of6.M0(2131754068, null);
                                        pdVar4.U = of6.M0(2131754070, null);
                                    } else {
                                        r6 = 0;
                                        pdVar4.S = of6.M0(2131754079, null);
                                        pdVar4.U = of6.M0(2131754081, null);
                                    }
                                    alertDialog$Builder4.j(of6.M0(2131751555, r6), new md(this) {
                                        public final lw8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void n(defpackage.pd r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jw8.n(pd, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(of6.M0(2131752562, r6), r6);
                                    profileActivity.showDialog(pdVar4);
                                    TextView textView4 = (TextView) pdVar4.c(-1);
                                    if (textView4 != null) {
                                        uub.X(textView4, wtb.q7, profileActivity.A0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else if (i == 36) {
                                profileActivity.Y2();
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
                    profileActivity.S2(z2);
                }
            }
        }
    }
}
