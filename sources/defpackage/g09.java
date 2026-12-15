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
public final class g09 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public g09(ProfileActivity profileActivity, Context context) {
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
        mqa mqaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                xy8 xy8Var = profileActivity.O;
                if (xy8Var != null && (mqaVar = xy8Var.L0) != null && mqaVar.p0) {
                    profileActivity.Q3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.c3(false);
            } else if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                tw2 tw2Var = new tw2(bundle, profileActivity.A0);
                tw2Var.P = new uy8(profileActivity, X1);
                profileActivity.presentFragment(tw2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = jo4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", ii6.M0(2131745264, null));
                    j2.putString("selectAlertStringGroup", ii6.M0(2131745265, null));
                    om3 om3Var = new om3(j2);
                    om3Var.E2 = profileActivity;
                    profileActivity.presentFragment(om3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new tw2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = ii6.M0(2131751511, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ii6.M0(2131754088, null);
                        alertDialog$Builder.j(ii6.M0(2131751557, null), new qe8(this, X12, (byte) 15));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        profileActivity.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            gzb.X(textView, eyb.k7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.W2(false);
                } else if (i == 45) {
                    profileActivity.W2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new st8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    ayb aybVar = profileActivity.A0;
                    hl8 hl8Var = new hl8(this, (byte) 23);
                    Pattern pattern = dk.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        vy0 g = qs9.g(1, null, context, false);
                        iy0 iy0Var = g.w0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, j3f.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624176, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(bm.o());
                        textView2.setGravity(17);
                        textView2.setText(ii6.M0(2131751381, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = eyb.A6;
                        gzb.X(textView2, i12, aybVar);
                        linearLayout.addView(textView2, j3f.t(-1, -2, 17, 20, 0, 20, 14));
                        tt8 tt8Var = new tt8(context, aybVar);
                        tt8Var.a.l(ii6.M0(2131751380, null), false);
                        tt8Var.b.setText(ii6.M0(2131751377, null));
                        tt8Var.d.setVisibility(8);
                        ImageView imageView2 = tt8Var.c;
                        imageView2.setImageResource(2131231855);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        gzb.s(imageView2, i12, aybVar, mode);
                        linearLayout.addView(tt8Var, j3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        tt8 tt8Var2 = new tt8(context, aybVar);
                        tt8Var2.a.l(ii6.M0(2131751379, null), false);
                        tt8Var2.b.setText(ii6.M0(2131751376, null));
                        tt8Var2.d.setVisibility(8);
                        ImageView imageView3 = tt8Var2.c;
                        imageView3.setImageResource(2131231887);
                        gzb.s(imageView3, i12, aybVar, mode);
                        linearLayout.addView(tt8Var2, j3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        tt8 tt8Var3 = new tt8(context, aybVar);
                        tt8Var3.a.l(ii6.M0(2131751378, null), false);
                        tt8Var3.b.setText(ii6.M0(2131751375, null));
                        tt8Var3.d.setVisibility(8);
                        ImageView imageView4 = tt8Var3.c;
                        imageView4.setImageResource(2131231796);
                        gzb.s(imageView4, i12, aybVar, mode);
                        linearLayout.addView(tt8Var3, j3f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        o61 o61Var = new o61(aybVar, context, true);
                        o61Var.setOnClickListener(new t(zArr, iy0Var, (byte) 16));
                        o61Var.f();
                        o61Var.i(ii6.M0(2131751382, null), false, true);
                        linearLayout.addView(o61Var, j3f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        g.N = linearLayout;
                        g.show();
                        g.n(new ch2(zArr, hl8Var, (byte) 24));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new zq2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = ii6.J0(1, "DeleteTopics");
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = mj7.s1(i10).j4.f(profileActivity.f1, profileActivity.g1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    deVar2.U = ii6.a0("DeleteSelectedTopic", null, 2131751457, str2);
                    alertDialog$Builder2.j(ii6.M0(2131751557, null), new vd(this) {
                        public final g09 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void o(defpackage.de r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.e09.o(de, int):void");
                        }
                    });
                    alertDialog$Builder2.g(ii6.M0(2131752564, null), new jd8((byte) 11));
                    deVar2.show();
                    TextView textView3 = (TextView) deVar2.d(-1);
                    if (textView3 != null) {
                        gzb.X(textView3, eyb.k7, null);
                    }
                } else if (i == 24) {
                    pk9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(h8c.g0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    fb2 fb2Var = new fb2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        fb2Var.r0(chatFull);
                    } else {
                        fb2Var.s0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(fb2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X13 != null) {
                        Bundle j4 = jo4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        om3 om3Var2 = new om3(j4);
                        om3Var2.E2 = new fd8(this, X13, om3Var2, (byte) 3);
                        profileActivity.presentFragment(om3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.h3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = si3.E(encryptedChat.id);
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
                        qy6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = qy6.U1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        cg4.g(e, true);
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
                                ji2 ji2Var = new ji2(bundle4);
                                ji2Var.C0(profileActivity.v2);
                                profileActivity.presentFragment(ji2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.k3();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(tbb.f0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.n3();
                                return;
                            } else if (i == 38) {
                                profileActivity.e3();
                                return;
                            } else if (i == 48) {
                                v4d v4dVar = new v4d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                                v4dVar.g0 = true;
                                profileActivity.presentFragment(v4dVar);
                                return;
                            } else if (i == 39) {
                                Bundle j6 = e37.j(2, "type");
                                j6.putLong("dialog_id", -profileActivity.f1);
                                xs6 xs6Var = new xs6(j6, null);
                                xs6Var.c = profileActivity.v2;
                                profileActivity.presentFragment(xs6Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                String M02 = ii6.M0(2131754063, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M02;
                                deVar3.U = ii6.M0(2131754064, null);
                                alertDialog$Builder3.j(ii6.M0(2131744475, null), new vd(this) {
                                    public final g09 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void o(defpackage.de r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.e09.o(de, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(ii6.M0(2131752564, null), null);
                                profileActivity.showDialog(deVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                fv0.l(i9, profileActivity.e1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    jz8 jz8Var = profileActivity.o0;
                                    tt5 D = jz8Var.D(jz8Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        xf4.H(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File L = xf4.L(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !L.exists()) {
                                            L = new File(xf4.A(0), xf4.s("mp4", D.f));
                                        }
                                        if (L.exists()) {
                                            MediaController.b0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                                yc8 yc8Var = new yc8();
                                yc8Var.I = profileActivity;
                                profileActivity.presentFragment(yc8Var);
                                return;
                            } else if (i == 42) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (bm.g(profileActivity.getMessagesController().P2 + "/" + tlc.p(X14))) {
                                    m41.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new ig1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity.o0.F(realPosition);
                                if (F != null) {
                                    jz8 jz8Var2 = profileActivity.o0;
                                    ArrayList arrayList = jz8Var2.c1;
                                    ArrayList arrayList2 = jz8Var2.b1;
                                    ArrayList arrayList3 = jz8Var2.a1;
                                    ArrayList arrayList4 = jz8Var2.Z0;
                                    ArrayList arrayList5 = jz8Var2.X0;
                                    ArrayList arrayList6 = jz8Var2.V0;
                                    ArrayList arrayList7 = jz8Var2.Y0;
                                    ArrayList arrayList8 = jz8Var2.W0;
                                    ui7 ui7Var = jz8Var2.T0;
                                    if (ui7Var != null) {
                                        ui7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        jz8Var2.d1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = jz8Var2.U0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (tt5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (tt5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (tt5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (snc) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        jz8Var2.Q0 = (tt5) arrayList7.get(0);
                                    }
                                    TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = F.id;
                                    tL_inputPhoto.access_hash = F.access_hash;
                                    tL_inputPhoto.file_reference = F.file_reference;
                                    glc userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new iw8(this, userConfig, F, (byte) 5));
                                    UndoView undoView = profileActivity.M;
                                    long j7 = profileActivity.e1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j7, num, 22);
                                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize x = xf4.x(F.sizes, 800, false, null, false);
                                    if (X15 != null) {
                                        TLRPC.PhotoSize x2 = xf4.x(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = X15.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = x2.location;
                                        userProfilePhoto.photo_big = x.location;
                                        userConfig.v(X15);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        sv7.f(i7).k(sv7.l0, new Object[0]);
                                        profileActivity.p4(true);
                                    }
                                    jz8 jz8Var3 = profileActivity.o0;
                                    jz8Var3.E0.g();
                                    jz8Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (mj7.s1(i3).x2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    i5.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.o0.getRealPosition();
                                tt5 D2 = profileActivity.o0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    xf4.H(i4);
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    File L2 = xf4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        tt5 G = profileActivity.o0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        xf4.H(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = xf4.L(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.r0.p(L2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                jz8 jz8Var4 = profileActivity.o0;
                                tt5 D3 = jz8Var4.D(jz8Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    de deVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        deVar4.S = ii6.M0(2131754068, null);
                                        deVar4.U = ii6.M0(2131754070, null);
                                    } else {
                                        r6 = 0;
                                        deVar4.S = ii6.M0(2131754079, null);
                                        deVar4.U = ii6.M0(2131754081, null);
                                    }
                                    alertDialog$Builder4.j(ii6.M0(2131751557, r6), new vd(this) {
                                        public final g09 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void o(defpackage.de r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.e09.o(de, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(ii6.M0(2131752564, r6), r6);
                                    profileActivity.showDialog(deVar4);
                                    TextView textView4 = (TextView) deVar4.d(-1);
                                    if (textView4 != null) {
                                        gzb.X(textView4, eyb.k7, profileActivity.A0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else if (i == 36) {
                                profileActivity.j3();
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
                    profileActivity.d3(z2);
                }
            }
        }
    }
}
