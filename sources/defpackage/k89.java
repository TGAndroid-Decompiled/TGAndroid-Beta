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
public final class k89 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public k89(ProfileActivity profileActivity, Context context) {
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
        yza yzaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                f79 f79Var = profileActivity.R;
                if (f79Var != null && (yzaVar = f79Var.z0) != null && yzaVar.s0) {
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
                TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", a2.id);
                bundle.putBoolean("addContact", true);
                bz2 bz2Var = new bz2(bundle, profileActivity.D0);
                bz2Var.S = new a79(profileActivity, a2);
                profileActivity.presentFragment(bz2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
                    k.putString("selectAlertString", xo6.M0(2131745183, null));
                    k.putString("selectAlertStringGroup", xo6.M0(2131745184, null));
                    gq3 gq3Var = new gq3(k);
                    gq3Var.H2 = profileActivity;
                    profileActivity.presentFragment(gq3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.h1);
                    profileActivity.presentFragment(new bz2(bundle2, profileActivity.D0));
                } else if (i == 5) {
                    TLRPC.User a22 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                    if (a22 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M0 = xo6.M0(2131751475, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131754056, null);
                        alertDialog$Builder.j(xo6.M0(2131751521, null), new ol8(this, a22, (byte) 17));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        profileActivity.showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, profileActivity.D0);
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
                        new z19(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    h8c h8cVar = profileActivity.D0;
                    aq8 aq8Var = new aq8(this, (byte) 29);
                    Pattern pattern = el.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        i01 h = dg9.h(1, null, context, false);
                        vz0 vz0Var = h.z0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, mgf.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624193, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(cn.o());
                        textView2.setGravity(17);
                        textView2.setText(xo6.M0(2131751345, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = l8c.A6;
                        n9c.X(textView2, i12, h8cVar);
                        linearLayout.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 14));
                        a29 a29Var = new a29(context, h8cVar);
                        a29Var.a.l(xo6.M0(2131751344, null), false);
                        a29Var.b.setText(xo6.M0(2131751341, null));
                        a29Var.d.setVisibility(8);
                        ImageView imageView2 = a29Var.c;
                        imageView2.setImageResource(2131231860);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        n9c.s(imageView2, i12, h8cVar, mode);
                        linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        a29 a29Var2 = new a29(context, h8cVar);
                        a29Var2.a.l(xo6.M0(2131751343, null), false);
                        a29Var2.b.setText(xo6.M0(2131751340, null));
                        a29Var2.d.setVisibility(8);
                        ImageView imageView3 = a29Var2.c;
                        imageView3.setImageResource(2131231892);
                        n9c.s(imageView3, i12, h8cVar, mode);
                        linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        a29 a29Var3 = new a29(context, h8cVar);
                        a29Var3.a.l(xo6.M0(2131751342, null), false);
                        a29Var3.b.setText(xo6.M0(2131751339, null));
                        a29Var3.d.setVisibility(8);
                        ImageView imageView4 = a29Var3.c;
                        imageView4.setImageResource(2131231801);
                        n9c.s(imageView4, i12, h8cVar, mode);
                        linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        f81 f81Var = new f81(h8cVar, context, true);
                        f81Var.setOnClickListener(new s(zArr, vz0Var, (byte) 16));
                        f81Var.f();
                        f81Var.i(xo6.M0(2131751346, null), false, true);
                        linearLayout.addView(f81Var, mgf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.Q = linearLayout;
                        h.show();
                        h.m(new jj2(zArr, aq8Var, (byte) 25));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new it2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = xo6.J0(1, "DeleteTopics");
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic g = pq7.v1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                    if (g == null) {
                        str2 = "topic";
                    } else {
                        str2 = g.title;
                    }
                    efVar2.X = xo6.a0("DeleteSelectedTopic", null, 2131751421, str2);
                    alertDialog$Builder2.j(xo6.M0(2131751521, null), new we(this) {
                        public final k89 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void y(defpackage.ef r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.i89.y(ef, int):void");
                        }
                    });
                    alertDialog$Builder2.g(xo6.M0(2131752532, null), new qf8((byte) 16));
                    efVar2.show();
                    TextView textView3 = (TextView) efVar2.d(-1);
                    if (textView3 != null) {
                        n9c.X(textView3, l8c.k7, null);
                    }
                } else if (i == 24) {
                    gt9.B0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.t1) {
                        profileActivity.presentFragment(wic.m0(profileActivity.i1, profileActivity.j1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j2 = profileActivity.i1;
                    if (j2 != 0) {
                        bundle3.putLong("chat_id", j2);
                    } else if (profileActivity.v2) {
                        bundle3.putLong("user_id", profileActivity.h1);
                    }
                    jd2 jd2Var = new jd2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.y2;
                    if (chatFull != null) {
                        jd2Var.y0(chatFull);
                    } else {
                        jd2Var.z0(profileActivity.z2);
                    }
                    profileActivity.presentFragment(jd2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User a23 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                    if (a23 != null) {
                        Bundle k2 = rl4.k(2, "onlySelect", "dialogsType", true);
                        k2.putBoolean("resetDelegate", false);
                        k2.putBoolean("closeFragment", false);
                        gq3 gq3Var2 = new gq3(k2);
                        gq3Var2.H2 = new kl8(this, a23, gq3Var2, (byte) 3);
                        profileActivity.presentFragment(gq3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.s3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.H2 != null) {
                            j = km3.E(encryptedChat.id);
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
                        x57 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = x57.X1;
                        mediaDataController.A0(j, 0, null);
                    } catch (Exception e) {
                        tk4.g(e, true);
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
                                qk2 qk2Var = new qk2(bundle4);
                                qk2Var.J0(profileActivity.y2);
                                profileActivity.presentFragment(qk2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.v3();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(llb.l0(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.i1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.z3();
                                return;
                            } else if (i == 38) {
                                profileActivity.p3();
                                return;
                            } else if (i == 48) {
                                thd thdVar = new thd(profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1)));
                                thdVar.j0 = true;
                                profileActivity.presentFragment(thdVar);
                                return;
                            } else if (i == 39) {
                                Bundle i13 = dg9.i(2, "type");
                                i13.putLong("dialog_id", -profileActivity.i1);
                                f07 f07Var = new f07(i13, null);
                                f07Var.c = profileActivity.y2;
                                profileActivity.presentFragment(f07Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                                String M02 = xo6.M0(2131754031, null);
                                ef efVar3 = alertDialog$Builder3.a;
                                efVar3.V = M02;
                                efVar3.X = xo6.M0(2131754032, null);
                                alertDialog$Builder3.j(xo6.M0(2131744365, null), new we(this) {
                                    public final k89 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void y(defpackage.ef r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.i89.y(ef, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                                profileActivity.showDialog(efVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                sw0.l(i9, profileActivity.h1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || g41.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    r79 r79Var = profileActivity.r0;
                                    xz5 D = r79Var.D(r79Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        ok4.I(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File M = ok4.M(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !M.exists()) {
                                            M = new File(ok4.B(0), ok4.t("mp4", D.f));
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
                                dl8 dl8Var = new dl8();
                                dl8Var.L = profileActivity;
                                profileActivity.presentFragment(dl8Var);
                                return;
                            } else if (i == 42) {
                                TLRPC.User a24 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                                if (cn.g(profileActivity.getMessagesController().S2 + "/" + uwc.p(a24))) {
                                    d61.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new ai1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity.r0.F(realPosition);
                                if (F != null) {
                                    r79 r79Var2 = profileActivity.r0;
                                    ArrayList arrayList = r79Var2.f1;
                                    ArrayList arrayList2 = r79Var2.e1;
                                    ArrayList arrayList3 = r79Var2.d1;
                                    ArrayList arrayList4 = r79Var2.c1;
                                    ArrayList arrayList5 = r79Var2.a1;
                                    ArrayList arrayList6 = r79Var2.Y0;
                                    ArrayList arrayList7 = r79Var2.b1;
                                    ArrayList arrayList8 = r79Var2.Z0;
                                    yp7 yp7Var = r79Var2.W0;
                                    if (yp7Var != null) {
                                        yp7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        r79Var2.g1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = r79Var2.X0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (xz5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (xz5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (xz5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (dzc) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        r79Var2.T0 = (xz5) arrayList7.get(0);
                                    }
                                    TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = F.id;
                                    tL_inputPhoto.access_hash = F.access_hash;
                                    tL_inputPhoto.file_reference = F.file_reference;
                                    hwc userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new zi8(this, userConfig, F, (byte) 8));
                                    UndoView undoView = profileActivity.P;
                                    long j4 = profileActivity.h1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j4, num, 22);
                                    TLRPC.User a25 = profileActivity.getMessagesController().a2(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize y = ok4.y(F.sizes, 800, false, null, false);
                                    if (a25 != null) {
                                        TLRPC.PhotoSize y2 = ok4.y(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = a25.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = y2.location;
                                        userProfilePhoto.photo_big = y.location;
                                        userConfig.v(a25);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        j38.f(i7).k(j38.l0, new Object[0]);
                                        profileActivity.B4(true);
                                    }
                                    r79 r79Var3 = profileActivity.r0;
                                    r79Var3.H0.g();
                                    r79Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (pq7.v1(i3).A2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    i5.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.r0.getRealPosition();
                                xz5 D2 = profileActivity.r0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    ok4.I(i4);
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    File M2 = ok4.M(D2.f, PhotoViewer.o0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        xz5 G = profileActivity.r0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        ok4.I(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = ok4.M(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.u0.p(M2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                                r79 r79Var4 = profileActivity.r0;
                                xz5 D3 = r79Var4.D(r79Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    ef efVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        efVar4.V = xo6.M0(2131754036, null);
                                        efVar4.X = xo6.M0(2131754038, null);
                                    } else {
                                        r6 = 0;
                                        efVar4.V = xo6.M0(2131754047, null);
                                        efVar4.X = xo6.M0(2131754049, null);
                                    }
                                    alertDialog$Builder4.j(xo6.M0(2131751521, r6), new we(this) {
                                        public final k89 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void y(defpackage.ef r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.i89.y(ef, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(xo6.M0(2131752532, r6), r6);
                                    profileActivity.showDialog(efVar4);
                                    TextView textView4 = (TextView) efVar4.d(-1);
                                    if (textView4 != null) {
                                        n9c.X(textView4, l8c.k7, profileActivity.D0);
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
