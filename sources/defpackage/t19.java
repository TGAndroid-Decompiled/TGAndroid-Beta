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
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class t19 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public t19(ProfileActivity profileActivity, Context context) {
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
        hsa hsaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                o09 o09Var = profileActivity.O;
                if (o09Var != null && (hsaVar = o09Var.w0) != null && hsaVar.p0) {
                    profileActivity.S3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.e3(false);
            } else if (i == 1) {
                TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Z1.id);
                bundle.putBoolean("addContact", true);
                qw2 qw2Var = new qw2(bundle, profileActivity.A0);
                qw2Var.P = new k09(profileActivity, Z1);
                profileActivity.presentFragment(qw2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = ho4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", wi6.M0(2131745214, null));
                    j2.putString("selectAlertStringGroup", wi6.M0(2131745215, null));
                    om3 om3Var = new om3(j2);
                    om3Var.E2 = profileActivity;
                    profileActivity.presentFragment(om3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new qw2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User Z12 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                    if (Z12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = wi6.M0(2131751508, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131754088, null);
                        alertDialog$Builder.j(wi6.M0(2131751554, null), new if8(this, Z12, (byte) 16));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        profileActivity.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.Y2(false);
                } else if (i == 45) {
                    profileActivity.Y2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new lv8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    k0c k0cVar = profileActivity.A0;
                    zm8 zm8Var = new zm8(this, (byte) 22);
                    Pattern pattern = dk.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        ry0 g = nu9.g(1, null, context, false);
                        ey0 ey0Var = g.w0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, o6f.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624177, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(bm.o());
                        textView2.setGravity(17);
                        textView2.setText(wi6.M0(2131751378, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = p0c.A6;
                        r1c.X(textView2, i12, k0cVar);
                        linearLayout.addView(textView2, o6f.t(-1, -2, 17, 20, 0, 20, 14));
                        mv8 mv8Var = new mv8(context, k0cVar);
                        mv8Var.a.l(wi6.M0(2131751377, null), false);
                        mv8Var.b.setText(wi6.M0(2131751374, null));
                        mv8Var.d.setVisibility(8);
                        ImageView imageView2 = mv8Var.c;
                        imageView2.setImageResource(2131231859);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        r1c.s(imageView2, i12, k0cVar, mode);
                        linearLayout.addView(mv8Var, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        mv8 mv8Var2 = new mv8(context, k0cVar);
                        mv8Var2.a.l(wi6.M0(2131751376, null), false);
                        mv8Var2.b.setText(wi6.M0(2131751373, null));
                        mv8Var2.d.setVisibility(8);
                        ImageView imageView3 = mv8Var2.c;
                        imageView3.setImageResource(2131231891);
                        r1c.s(imageView3, i12, k0cVar, mode);
                        linearLayout.addView(mv8Var2, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        mv8 mv8Var3 = new mv8(context, k0cVar);
                        mv8Var3.a.l(wi6.M0(2131751375, null), false);
                        mv8Var3.b.setText(wi6.M0(2131751372, null));
                        mv8Var3.d.setVisibility(8);
                        ImageView imageView4 = mv8Var3.c;
                        imageView4.setImageResource(2131231800);
                        r1c.s(imageView4, i12, k0cVar, mode);
                        linearLayout.addView(mv8Var3, o6f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        l61 l61Var = new l61(k0cVar, context, true);
                        l61Var.setOnClickListener(new t(zArr, ey0Var, (byte) 16));
                        l61Var.f();
                        l61Var.i(wi6.M0(2131751379, null), false, true);
                        linearLayout.addView(l61Var, o6f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        g.N = linearLayout;
                        g.show();
                        g.n(new ch2(zArr, zm8Var, (byte) 24));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().u5(profileActivity.e1, 0, false, new xq2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = wi6.J0(1, "DeleteTopics");
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic g2 = pk7.u1(i10).j4.g(profileActivity.f1, profileActivity.g1);
                    if (g2 == null) {
                        str2 = "topic";
                    } else {
                        str2 = g2.title;
                    }
                    deVar2.U = wi6.a0("DeleteSelectedTopic", null, 2131751454, str2);
                    alertDialog$Builder2.j(wi6.M0(2131751554, null), new vd(this) {
                        public final t19 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void u(defpackage.de r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.u(de, int):void");
                        }
                    });
                    alertDialog$Builder2.g(wi6.M0(2131752564, null), new ze8((byte) 11));
                    deVar2.show();
                    TextView textView3 = (TextView) deVar2.d(-1);
                    if (textView3 != null) {
                        r1c.X(textView3, p0c.k7, null);
                    }
                } else if (i == 24) {
                    mm9.B0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(yac.f0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    eb2 eb2Var = new eb2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        eb2Var.r0(chatFull);
                    } else {
                        eb2Var.s0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(eb2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User Z13 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                    if (Z13 != null) {
                        Bundle j4 = ho4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        om3 om3Var2 = new om3(j4);
                        om3Var2.E2 = new ve8(this, Z13, om3Var2, (byte) 3);
                        profileActivity.presentFragment(om3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.j3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = qi3.E(encryptedChat.id);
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
                        uz6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = uz6.U1;
                        mediaDataController.A0(j, 0, null);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                } else {
                    if (i != 15) {
                        if (i == 16) {
                            i2 = 16;
                        } else if (i == 17) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", profileActivity.f1);
                            bundle4.putInt("type", 2);
                            bundle4.putBoolean("open_search", true);
                            ji2 ji2Var = new ji2(bundle4);
                            ji2Var.C0(profileActivity.v2);
                            profileActivity.presentFragment(ji2Var);
                            return;
                        } else if (i == 18) {
                            profileActivity.m3();
                            return;
                        } else if (i == 19) {
                            profileActivity.presentFragment(pdb.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                            return;
                        } else if (i == 22) {
                            profileActivity.p3();
                            return;
                        } else if (i == 38) {
                            profileActivity.g3();
                            return;
                        } else if (i == 48) {
                            e8d e8dVar = new e8d(profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)));
                            e8dVar.g0 = true;
                            profileActivity.presentFragment(e8dVar);
                            return;
                        } else if (i == 39) {
                            Bundle j6 = j47.j(2, "type");
                            j6.putLong("dialog_id", -profileActivity.f1);
                            bu6 bu6Var = new bu6(j6, null);
                            bu6Var.c = profileActivity.v2;
                            profileActivity.presentFragment(bu6Var);
                            return;
                        } else if (i == 20) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                            String M02 = wi6.M0(2131754063, null);
                            de deVar3 = alertDialog$Builder3.a;
                            deVar3.S = M02;
                            deVar3.U = wi6.M0(2131754064, null);
                            alertDialog$Builder3.j(wi6.M0(2131744396, null), new vd(this) {
                                public final t19 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void u(defpackage.de r13, int r14) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.u(de, int):void");
                                }
                            });
                            alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                            profileActivity.showDialog(deVar3);
                            return;
                        } else if (i == 44) {
                            i9 = ((e) profileActivity).currentAccount;
                            bv0.l(i9, profileActivity.e1);
                            return;
                        } else if (i == 21) {
                            if (profileActivity.getParentActivity() != null) {
                                if ((Build.VERSION.SDK_INT <= 28 || l21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                    return;
                                }
                                a19 a19Var = profileActivity.o0;
                                gu5 D = a19Var.D(a19Var.getRealPosition());
                                if (D != null) {
                                    if (D.p == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i8 = ((e) profileActivity).currentAccount;
                                    uf4.I(i8);
                                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                    if (z) {
                                        str3 = "mp4";
                                    }
                                    File M = uf4.M(tL_fileLocationToBeDeprecated2, str3, true, true);
                                    if (z && !M.exists()) {
                                        M = new File(uf4.B(0), uf4.t("mp4", D.f));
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
                            oe8 oe8Var = new oe8();
                            oe8Var.I = profileActivity;
                            profileActivity.presentFragment(oe8Var);
                            return;
                        } else if (i == 42) {
                            TLRPC.User Z14 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                            if (bm.g(profileActivity.getMessagesController().P2 + "/" + moc.p(Z14))) {
                                j41.b0(profileActivity).k(false).j();
                                return;
                            }
                            return;
                        } else if (i == 43) {
                            profileActivity.presentFragment(new fg1(null));
                            return;
                        } else if (i == 31) {
                            profileActivity.presentFragment(new e(null));
                            return;
                        } else if (i == 33) {
                            int realPosition = profileActivity.o0.getRealPosition();
                            TLRPC.Photo F = profileActivity.o0.F(realPosition);
                            if (F != null) {
                                a19 a19Var2 = profileActivity.o0;
                                ArrayList arrayList = a19Var2.c1;
                                ArrayList arrayList2 = a19Var2.b1;
                                ArrayList arrayList3 = a19Var2.a1;
                                ArrayList arrayList4 = a19Var2.Z0;
                                ArrayList arrayList5 = a19Var2.X0;
                                ArrayList arrayList6 = a19Var2.V0;
                                ArrayList arrayList7 = a19Var2.Y0;
                                ArrayList arrayList8 = a19Var2.W0;
                                yj7 yj7Var = a19Var2.T0;
                                if (yj7Var != null) {
                                    yj7Var.c(realPosition);
                                } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                    a19Var2.d1++;
                                    arrayList8.remove(realPosition);
                                    arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                    arrayList6.remove(realPosition);
                                    arrayList6.add(0, (String) arrayList6.get(realPosition));
                                    ArrayList arrayList9 = a19Var2.U0;
                                    arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                    arrayList5.remove(realPosition);
                                    arrayList5.add(0, (gu5) arrayList5.get(realPosition));
                                    arrayList7.remove(realPosition);
                                    arrayList7.add(0, (gu5) arrayList7.get(realPosition));
                                    arrayList4.remove(realPosition);
                                    arrayList4.add(0, (gu5) arrayList4.get(realPosition));
                                    arrayList3.remove(realPosition);
                                    arrayList3.add(0, (vqc) arrayList3.get(realPosition));
                                    arrayList2.remove(realPosition);
                                    arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                    arrayList.remove(realPosition);
                                    arrayList.add(0, (Float) arrayList.get(realPosition));
                                    a19Var2.Q0 = (gu5) arrayList7.get(0);
                                }
                                TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                                tL_inputPhoto.id = F.id;
                                tL_inputPhoto.access_hash = F.access_hash;
                                tL_inputPhoto.file_reference = F.file_reference;
                                znc userConfig = profileActivity.getUserConfig();
                                profileActivity.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new lc8(this, userConfig, F, (byte) 8));
                                UndoView undoView = profileActivity.M;
                                long j7 = profileActivity.e1;
                                if (F.video_sizes.isEmpty()) {
                                    num = null;
                                } else {
                                    num = 1;
                                }
                                undoView.m(j7, num, 22);
                                TLRPC.User Z15 = profileActivity.getMessagesController().Z1(Long.valueOf(userConfig.n));
                                TLRPC.PhotoSize y = uf4.y(F.sizes, 800, false, null, false);
                                if (Z15 != null) {
                                    TLRPC.PhotoSize y2 = uf4.y(F.sizes, 90, false, null, false);
                                    TLRPC.UserProfilePhoto userProfilePhoto = Z15.photo;
                                    userProfilePhoto.photo_id = F.id;
                                    userProfilePhoto.photo_small = y2.location;
                                    userProfilePhoto.photo_big = y.location;
                                    userConfig.v(Z15);
                                    userConfig.u(true);
                                    i7 = ((e) profileActivity).currentAccount;
                                    xw7.f(i7).k(xw7.l0, new Object[0]);
                                    profileActivity.r4(true);
                                }
                                a19 a19Var3 = profileActivity.o0;
                                a19Var3.E0.g();
                                a19Var3.L();
                                return;
                            }
                            return;
                        } else if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (pk7.u1(i3).y2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition2 = profileActivity.o0.getRealPosition();
                            gu5 D2 = profileActivity.o0.D(realPosition2);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                uf4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.f9;
                                File M2 = uf4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                if (D2.p == 2) {
                                    z2 = true;
                                }
                                if (z2) {
                                    gu5 G = profileActivity.o0.G(realPosition2);
                                    i5 = ((e) profileActivity).currentAccount;
                                    uf4.I(i5);
                                    if (G == null) {
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        tL_fileLocationToBeDeprecated = G.f;
                                    }
                                    str = uf4.M(tL_fileLocationToBeDeprecated, PhotoViewer.p0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(M2.getAbsolutePath(), str, z2);
                                return;
                            }
                            return;
                        } else if (i == 35) {
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                            a19 a19Var4 = profileActivity.o0;
                            gu5 D3 = a19Var4.D(a19Var4.getRealPosition());
                            if (D3 != null) {
                                byte b = D3.p;
                                de deVar4 = alertDialog$Builder4.a;
                                if (b == 2) {
                                    r6 = 0;
                                    deVar4.S = wi6.M0(2131754068, null);
                                    deVar4.U = wi6.M0(2131754070, null);
                                } else {
                                    r6 = 0;
                                    deVar4.S = wi6.M0(2131754079, null);
                                    deVar4.U = wi6.M0(2131754081, null);
                                }
                                alertDialog$Builder4.j(wi6.M0(2131751554, r6), new vd(this) {
                                    public final t19 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void u(defpackage.de r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.u(de, int):void");
                                    }
                                });
                                alertDialog$Builder4.g(wi6.M0(2131752564, r6), r6);
                                profileActivity.showDialog(deVar4);
                                TextView textView4 = (TextView) deVar4.d(-1);
                                if (textView4 != null) {
                                    r1c.X(textView4, p0c.k7, profileActivity.A0);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 36) {
                            profileActivity.l3();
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
                    profileActivity.f3(z2);
                }
            }
        }
    }
}
