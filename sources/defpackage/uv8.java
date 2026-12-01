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
public final class uv8 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public uv8(ProfileActivity profileActivity, Context context) {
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
        bma bmaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                yv8 yv8Var = profileActivity.O;
                if (yv8Var != null && (bmaVar = yv8Var.L0) != null && bmaVar.o0) {
                    profileActivity.E3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.Q2(false);
            } else if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                fv2 fv2Var = new fv2(bundle, profileActivity.A0);
                fv2Var.P = new nu8(profileActivity, X1);
                profileActivity.presentFragment(fv2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = of4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", ve6.M0(2131745350, null));
                    j2.putString("selectAlertStringGroup", ve6.M0(2131745351, null));
                    yk3 yk3Var = new yk3(j2);
                    yk3Var.E2 = profileActivity;
                    profileActivity.presentFragment(yk3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new fv2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = ve6.M0(2131751509, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131754088, null);
                        alertDialog$Builder.j(ve6.M0(2131751555, null), new vc8(this, X12, (byte) 13));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        profileActivity.showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            aub.X(textView, ctb.q7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.K2(false);
                } else if (i == 45) {
                    profileActivity.K2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new np8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    ysb ysbVar = profileActivity.A0;
                    dl8 dl8Var = new dl8(this, (byte) 11);
                    Pattern pattern = ij.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        yx0 h = mm9.h(1, null, context, false);
                        lx0 lx0Var = h.w0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, uxe.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624175, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(gl.o());
                        textView2.setGravity(17);
                        textView2.setText(ve6.M0(2131751379, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = ctb.G6;
                        aub.X(textView2, i12, ysbVar);
                        linearLayout.addView(textView2, uxe.t(-1, -2, 17, 20, 0, 20, 14));
                        op8 op8Var = new op8(context, ysbVar);
                        op8Var.a.l(ve6.M0(2131751378, null), false);
                        op8Var.b.setText(ve6.M0(2131751375, null));
                        op8Var.d.setVisibility(8);
                        ImageView imageView2 = op8Var.c;
                        imageView2.setImageResource(2131231854);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        aub.s(imageView2, i12, ysbVar, mode);
                        linearLayout.addView(op8Var, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        op8 op8Var2 = new op8(context, ysbVar);
                        op8Var2.a.l(ve6.M0(2131751377, null), false);
                        op8Var2.b.setText(ve6.M0(2131751374, null));
                        op8Var2.d.setVisibility(8);
                        ImageView imageView3 = op8Var2.c;
                        imageView3.setImageResource(2131231886);
                        aub.s(imageView3, i12, ysbVar, mode);
                        linearLayout.addView(op8Var2, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        op8 op8Var3 = new op8(context, ysbVar);
                        op8Var3.a.l(ve6.M0(2131751376, null), false);
                        op8Var3.b.setText(ve6.M0(2131751373, null));
                        op8Var3.d.setVisibility(8);
                        ImageView imageView4 = op8Var3.c;
                        imageView4.setImageResource(2131231795);
                        aub.s(imageView4, i12, ysbVar, mode);
                        linearLayout.addView(op8Var3, uxe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        o51 o51Var = new o51(ysbVar, context, true);
                        o51Var.setOnClickListener(new t(zArr, lx0Var, (byte) 16));
                        o51Var.f();
                        o51Var.i(ve6.M0(2131751380, null), false, true);
                        linearLayout.addView(o51Var, uxe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.N = linearLayout;
                        h.show();
                        h.n(new yf2(zArr, dl8Var, (byte) 23));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().r5(profileActivity.e1, 0, false, new rp2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = ve6.J0(1, "DeleteTopics");
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = fg7.s1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    hdVar2.U = ve6.a0("DeleteSelectedTopic", null, 2131751455, str2);
                    alertDialog$Builder2.j(ve6.M0(2131751555, null), new ed(this) {
                        public final uv8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void r(defpackage.hd r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.sv8.r(hd, int):void");
                        }
                    });
                    alertDialog$Builder2.g(ve6.M0(2131752562, null), new ze8((byte) 6));
                    hdVar2.show();
                    TextView textView3 = (TextView) hdVar2.c(-1);
                    if (textView3 != null) {
                        aub.X(textView3, ctb.q7, null);
                    }
                } else if (i == 24) {
                    ig9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(b3c.e0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    ha2 ha2Var = new ha2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        ha2Var.p0(chatFull);
                    } else {
                        ha2Var.q0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(ha2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X13 != null) {
                        Bundle j4 = of4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        yk3 yk3Var2 = new yk3(j4);
                        yk3Var2.E2 = new x88(this, X13, yk3Var2, (byte) 3);
                        profileActivity.presentFragment(yk3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.V2();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = bh3.E(encryptedChat.id);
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
                        ov6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = ov6.U1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        ae4.g(e, true);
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
                            eh2 eh2Var = new eh2(bundle4);
                            eh2Var.A0(profileActivity.v2);
                            profileActivity.presentFragment(eh2Var);
                            return;
                        } else if (i == 18) {
                            profileActivity.Y2();
                            return;
                        } else if (i == 19) {
                            profileActivity.presentFragment(v6b.d0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                            return;
                        } else if (i == 22) {
                            profileActivity.b3();
                            return;
                        } else if (i == 38) {
                            profileActivity.S2();
                            return;
                        } else if (i == 48) {
                            nzc nzcVar = new nzc(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                            nzcVar.g0 = true;
                            profileActivity.presentFragment(nzcVar);
                            return;
                        } else if (i == 39) {
                            Bundle j6 = sw6.j(2, "type");
                            j6.putLong("dialog_id", -profileActivity.f1);
                            kp6 kp6Var = new kp6(j6, null);
                            kp6Var.c = profileActivity.v2;
                            profileActivity.presentFragment(kp6Var);
                            return;
                        } else if (i == 20) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                            String M02 = ve6.M0(2131754063, null);
                            hd hdVar3 = alertDialog$Builder3.a;
                            hdVar3.S = M02;
                            hdVar3.U = ve6.M0(2131754064, null);
                            alertDialog$Builder3.j(ve6.M0(2131744564, null), new ed(this) {
                                public final uv8 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void r(defpackage.hd r13, int r14) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.sv8.r(hd, int):void");
                                }
                            });
                            alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
                            profileActivity.showDialog(hdVar3);
                            return;
                        } else if (i == 44) {
                            i9 = ((e) profileActivity).currentAccount;
                            iu0.l(i9, profileActivity.e1);
                            return;
                        } else if (i == 21) {
                            if (profileActivity.getParentActivity() != null) {
                                if ((Build.VERSION.SDK_INT <= 28 || r11.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                    return;
                                }
                                bv8 bv8Var = profileActivity.o0;
                                jq5 D = bv8Var.D(bv8Var.getRealPosition());
                                if (D != null) {
                                    if (D.p == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i8 = ((e) profileActivity).currentAccount;
                                    vd4.H(i8);
                                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                    if (z) {
                                        str3 = "mp4";
                                    }
                                    File L = vd4.L(tL_fileLocationToBeDeprecated2, str3, true, true);
                                    if (z && !L.exists()) {
                                        L = new File(vd4.A(0), vd4.s("mp4", D.f));
                                    }
                                    if (L.exists()) {
                                        MediaController.g0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new ra((byte) 5, this, z));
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
                            q88 q88Var = new q88();
                            q88Var.I = profileActivity;
                            profileActivity.presentFragment(q88Var);
                            return;
                        } else if (i == 42) {
                            TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                            if (gl.g(profileActivity.getMessagesController().N2 + "/" + ogc.p(X14))) {
                                p31.b0(profileActivity).k(false).j();
                                return;
                            }
                            return;
                        } else if (i == 43) {
                            profileActivity.presentFragment(new jf1(null));
                            return;
                        } else if (i == 31) {
                            profileActivity.presentFragment(new e(null));
                            return;
                        } else if (i == 33) {
                            int realPosition = profileActivity.o0.getRealPosition();
                            TLRPC.Photo F = profileActivity.o0.F(realPosition);
                            if (F != null) {
                                bv8 bv8Var2 = profileActivity.o0;
                                ArrayList arrayList = bv8Var2.c1;
                                ArrayList arrayList2 = bv8Var2.b1;
                                ArrayList arrayList3 = bv8Var2.a1;
                                ArrayList arrayList4 = bv8Var2.Z0;
                                ArrayList arrayList5 = bv8Var2.X0;
                                ArrayList arrayList6 = bv8Var2.V0;
                                ArrayList arrayList7 = bv8Var2.Y0;
                                ArrayList arrayList8 = bv8Var2.W0;
                                of7 of7Var = bv8Var2.T0;
                                if (of7Var != null) {
                                    of7Var.c(realPosition);
                                } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                    bv8Var2.d1++;
                                    arrayList8.remove(realPosition);
                                    arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                    arrayList6.remove(realPosition);
                                    arrayList6.add(0, (String) arrayList6.get(realPosition));
                                    ArrayList arrayList9 = bv8Var2.U0;
                                    arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                    arrayList5.remove(realPosition);
                                    arrayList5.add(0, (jq5) arrayList5.get(realPosition));
                                    arrayList7.remove(realPosition);
                                    arrayList7.add(0, (jq5) arrayList7.get(realPosition));
                                    arrayList4.remove(realPosition);
                                    arrayList4.add(0, (jq5) arrayList4.get(realPosition));
                                    arrayList3.remove(realPosition);
                                    arrayList3.add(0, (mic) arrayList3.get(realPosition));
                                    arrayList2.remove(realPosition);
                                    arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                    arrayList.remove(realPosition);
                                    arrayList.add(0, (Float) arrayList.get(realPosition));
                                    bv8Var2.Q0 = (jq5) arrayList7.get(0);
                                }
                                TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                tL_inputPhoto.id = F.id;
                                tL_inputPhoto.access_hash = F.access_hash;
                                tL_inputPhoto.file_reference = F.file_reference;
                                bgc userConfig = profileActivity.getUserConfig();
                                profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new cs8(this, userConfig, F, (byte) 5));
                                UndoView undoView = profileActivity.M;
                                long j7 = profileActivity.e1;
                                if (F.video_sizes.isEmpty()) {
                                    num = null;
                                } else {
                                    num = 1;
                                }
                                undoView.m(j7, num, 22);
                                TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                                TLRPC.PhotoSize x = vd4.x(F.sizes, 800, false, null, false);
                                if (X15 != null) {
                                    TLRPC.PhotoSize x2 = vd4.x(F.sizes, 90, false, null, false);
                                    TLRPC.UserProfilePhoto userProfilePhoto = X15.photo;
                                    userProfilePhoto.photo_id = F.id;
                                    userProfilePhoto.photo_small = x2.location;
                                    userProfilePhoto.photo_big = x.location;
                                    userConfig.v(X15);
                                    userConfig.u(true);
                                    i7 = ((e) profileActivity).currentAccount;
                                    nr7.f(i7).k(nr7.j0, new Object[0]);
                                    profileActivity.d4(true);
                                }
                                bv8 bv8Var3 = profileActivity.o0;
                                bv8Var3.E0.g();
                                bv8Var3.L();
                                return;
                            }
                            return;
                        } else if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (fg7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition2 = profileActivity.o0.getRealPosition();
                            jq5 D2 = profileActivity.o0.D(realPosition2);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                vd4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File L2 = vd4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                if (D2.p == 2) {
                                    z2 = true;
                                }
                                if (z2) {
                                    jq5 G = profileActivity.o0.G(realPosition2);
                                    i5 = ((e) profileActivity).currentAccount;
                                    vd4.H(i5);
                                    if (G == null) {
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        tL_fileLocationToBeDeprecated = G.f;
                                    }
                                    str = vd4.L(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(L2.getAbsolutePath(), str, z2);
                                return;
                            }
                            return;
                        } else if (i == 35) {
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                            bv8 bv8Var4 = profileActivity.o0;
                            jq5 D3 = bv8Var4.D(bv8Var4.getRealPosition());
                            if (D3 != null) {
                                byte b = D3.p;
                                hd hdVar4 = alertDialog$Builder4.a;
                                if (b == 2) {
                                    r6 = 0;
                                    hdVar4.S = ve6.M0(2131754068, null);
                                    hdVar4.U = ve6.M0(2131754070, null);
                                } else {
                                    r6 = 0;
                                    hdVar4.S = ve6.M0(2131754079, null);
                                    hdVar4.U = ve6.M0(2131754081, null);
                                }
                                alertDialog$Builder4.j(ve6.M0(2131751555, r6), new ed(this) {
                                    public final uv8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void r(defpackage.hd r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv8.r(hd, int):void");
                                    }
                                });
                                alertDialog$Builder4.g(ve6.M0(2131752562, r6), r6);
                                profileActivity.showDialog(hdVar4);
                                TextView textView4 = (TextView) hdVar4.c(-1);
                                if (textView4 != null) {
                                    aub.X(textView4, ctb.q7, profileActivity.A0);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 36) {
                            profileActivity.X2();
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
                    profileActivity.R2(z2);
                }
            }
        }
    }
}
