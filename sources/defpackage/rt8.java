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
public final class rt8 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public rt8(ProfileActivity profileActivity, Context context) {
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
        wja wjaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                vt8 vt8Var = profileActivity.O;
                if (vt8Var != null && (wjaVar = vt8Var.L0) != null && wjaVar.o0) {
                    profileActivity.I3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.T2(false);
            } else if (i == 1) {
                TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Y1.id);
                bundle.putBoolean("addContact", true);
                hv2 hv2Var = new hv2(bundle, profileActivity.A0);
                hv2Var.P = new ls8(profileActivity, Y1);
                profileActivity.presentFragment(hv2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = te4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", nd6.M0(2131745326, null));
                    j2.putString("selectAlertStringGroup", nd6.M0(2131745327, null));
                    bl3 bl3Var = new bl3(j2);
                    bl3Var.E2 = profileActivity;
                    profileActivity.presentFragment(bl3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new hv2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User Y12 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                    if (Y12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = nd6.M0(2131751485, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131754064, null);
                        alertDialog$Builder.j(nd6.M0(2131751531, null), new va8(this, Y12, (byte) 13));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        profileActivity.showDialog(ieVar);
                        TextView textView = (TextView) ieVar.c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.N2(false);
                } else if (i == 45) {
                    profileActivity.N2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new jn8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    wqb wqbVar = profileActivity.A0;
                    aj8 aj8Var = new aj8(this, (byte) 10);
                    Pattern pattern = jk.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        my0 h = mk9.h(1, null, context, false);
                        zx0 zx0Var = h.y0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, dve.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624173, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(hm.o());
                        textView2.setGravity(17);
                        textView2.setText(nd6.M0(2131751355, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = brb.G6;
                        asb.X(textView2, i12, wqbVar);
                        linearLayout.addView(textView2, dve.t(-1, -2, 17, 20, 0, 20, 14));
                        kn8 kn8Var = new kn8(context, wqbVar);
                        kn8Var.a.l(nd6.M0(2131751354, null), false);
                        kn8Var.b.setText(nd6.M0(2131751351, null));
                        kn8Var.d.setVisibility(8);
                        ImageView imageView2 = kn8Var.c;
                        imageView2.setImageResource(2131231852);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        asb.s(imageView2, i12, wqbVar, mode);
                        linearLayout.addView(kn8Var, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        kn8 kn8Var2 = new kn8(context, wqbVar);
                        kn8Var2.a.l(nd6.M0(2131751353, null), false);
                        kn8Var2.b.setText(nd6.M0(2131751350, null));
                        kn8Var2.d.setVisibility(8);
                        ImageView imageView3 = kn8Var2.c;
                        imageView3.setImageResource(2131231884);
                        asb.s(imageView3, i12, wqbVar, mode);
                        linearLayout.addView(kn8Var2, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        kn8 kn8Var3 = new kn8(context, wqbVar);
                        kn8Var3.a.l(nd6.M0(2131751352, null), false);
                        kn8Var3.b.setText(nd6.M0(2131751349, null));
                        kn8Var3.d.setVisibility(8);
                        ImageView imageView4 = kn8Var3.c;
                        imageView4.setImageResource(2131231793);
                        asb.s(imageView4, i12, wqbVar, mode);
                        linearLayout.addView(kn8Var3, dve.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        c61 c61Var = new c61(wqbVar, context, true);
                        c61Var.setOnClickListener(new t(zArr, zx0Var, (byte) 16));
                        c61Var.f();
                        c61Var.i(nd6.M0(2131751356, null), false, true);
                        linearLayout.addView(c61Var, dve.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.O = linearLayout;
                        h.show();
                        h.n(new bg2(zArr, aj8Var, (byte) 24));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new up2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = nd6.J0(1, "DeleteTopics");
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = ye7.t1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    ieVar2.U = nd6.a0("DeleteSelectedTopic", null, 2131751431, str2);
                    alertDialog$Builder2.j(nd6.M0(2131751531, null), new fe(this) {
                        public final rt8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void v(defpackage.ie r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.pt8.v(ie, int):void");
                        }
                    });
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), new vr8((byte) 1));
                    ieVar2.show();
                    TextView textView3 = (TextView) ieVar2.c(-1);
                    if (textView3 != null) {
                        asb.X(textView3, brb.q7, null);
                    }
                } else if (i == 24) {
                    he9.G0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(y0c.f0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    ja2 ja2Var = new ja2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        ja2Var.q0(chatFull);
                    } else {
                        ja2Var.r0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(ja2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User Y13 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                    if (Y13 != null) {
                        Bundle j4 = te4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        bl3 bl3Var2 = new bl3(j4);
                        bl3Var2.E2 = new w68(this, Y13, bl3Var2, (byte) 3);
                        profileActivity.presentFragment(bl3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.Y2();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = fh3.E(encryptedChat.id);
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
                        iu6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = iu6.U1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        fd4.g(e, true);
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
                                hh2 hh2Var = new hh2(bundle4);
                                hh2Var.B0(profileActivity.v2);
                                profileActivity.presentFragment(hh2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.b3();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(q4b.e0(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.f1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.f3();
                                return;
                            } else if (i == 38) {
                                profileActivity.V2();
                                return;
                            } else if (i == 48) {
                                jxc jxcVar = new jxc(profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1)));
                                jxcVar.g0 = true;
                                profileActivity.presentFragment(jxcVar);
                                return;
                            } else if (i == 39) {
                                Bundle j6 = ow6.j(2, "type");
                                j6.putLong("dialog_id", -profileActivity.f1);
                                co6 co6Var = new co6(j6, null);
                                co6Var.c = profileActivity.v2;
                                profileActivity.presentFragment(co6Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                String M02 = nd6.M0(2131754039, null);
                                ie ieVar3 = alertDialog$Builder3.a;
                                ieVar3.S = M02;
                                ieVar3.U = nd6.M0(2131754040, null);
                                alertDialog$Builder3.j(nd6.M0(2131744540, null), new fe(this) {
                                    public final rt8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void v(defpackage.ie r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt8.v(ie, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                                profileActivity.showDialog(ieVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                wu0.l(i9, profileActivity.e1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || f21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    ys8 ys8Var = profileActivity.o0;
                                    ep5 D = ys8Var.D(ys8Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        ad4.G(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File J = ad4.J(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !J.exists()) {
                                            J = new File(ad4.z(0), ad4.r("mp4", D.f));
                                        }
                                        if (J.exists()) {
                                            MediaController.g0(J.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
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
                                p68 p68Var = new p68();
                                p68Var.I = profileActivity;
                                profileActivity.presentFragment(p68Var);
                                return;
                            } else if (i == 42) {
                                TLRPC.User Y14 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                                if (hm.g(profileActivity.getMessagesController().N2 + "/" + nec.p(Y14))) {
                                    d41.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new vf1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity.o0.F(realPosition);
                                if (F != null) {
                                    ys8 ys8Var2 = profileActivity.o0;
                                    ArrayList arrayList = ys8Var2.c1;
                                    ArrayList arrayList2 = ys8Var2.b1;
                                    ArrayList arrayList3 = ys8Var2.a1;
                                    ArrayList arrayList4 = ys8Var2.Z0;
                                    ArrayList arrayList5 = ys8Var2.X0;
                                    ArrayList arrayList6 = ys8Var2.V0;
                                    ArrayList arrayList7 = ys8Var2.Y0;
                                    ArrayList arrayList8 = ys8Var2.W0;
                                    he7 he7Var = ys8Var2.T0;
                                    if (he7Var != null) {
                                        he7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        ys8Var2.d1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = ys8Var2.U0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (ep5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (ep5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (ep5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (kgc) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        ys8Var2.Q0 = (ep5) arrayList7.get(0);
                                    }
                                    TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = F.id;
                                    tL_inputPhoto.access_hash = F.access_hash;
                                    tL_inputPhoto.file_reference = F.file_reference;
                                    aec userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new dq8(this, userConfig, F, (byte) 4));
                                    UndoView undoView = profileActivity.M;
                                    long j7 = profileActivity.e1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j7, num, 22);
                                    TLRPC.User Y15 = profileActivity.getMessagesController().Y1(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize w = ad4.w(F.sizes, 800, false, null, false);
                                    if (Y15 != null) {
                                        TLRPC.PhotoSize w2 = ad4.w(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = Y15.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = w2.location;
                                        userProfilePhoto.photo_big = w.location;
                                        userConfig.v(Y15);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        op7.f(i7).k(op7.j0, new Object[0]);
                                        profileActivity.h4(true);
                                    }
                                    ys8 ys8Var3 = profileActivity.o0;
                                    ys8Var3.E0.g();
                                    ys8Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (ye7.t1(i3).y2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    i5.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.o0.getRealPosition();
                                ep5 D2 = profileActivity.o0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    ad4.G(i4);
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    File J2 = ad4.J(D2.f, PhotoViewer.o0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        ep5 G = profileActivity.o0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        ad4.G(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = ad4.J(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.r0.p(J2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                ys8 ys8Var4 = profileActivity.o0;
                                ep5 D3 = ys8Var4.D(ys8Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    ie ieVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        ieVar4.S = nd6.M0(2131754044, null);
                                        ieVar4.U = nd6.M0(2131754046, null);
                                    } else {
                                        r6 = 0;
                                        ieVar4.S = nd6.M0(2131754055, null);
                                        ieVar4.U = nd6.M0(2131754057, null);
                                    }
                                    alertDialog$Builder4.j(nd6.M0(2131751531, r6), new fe(this) {
                                        public final rt8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void v(defpackage.ie r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.pt8.v(ie, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(nd6.M0(2131752538, r6), r6);
                                    profileActivity.showDialog(ieVar4);
                                    TextView textView4 = (TextView) ieVar4.c(-1);
                                    if (textView4 != null) {
                                        asb.X(textView4, brb.q7, profileActivity.A0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else if (i == 36) {
                                profileActivity.a3();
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
                    profileActivity.U2(z2);
                }
            }
        }
    }
}
