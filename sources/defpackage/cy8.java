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
public final class cy8 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public cy8(ProfileActivity profileActivity, Context context) {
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
        loa loaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                vw8 vw8Var = profileActivity.O;
                if (vw8Var != null && (loaVar = vw8Var.L0) != null && loaVar.o0) {
                    profileActivity.P3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.b3(false);
            } else if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                dw2 dw2Var = new dw2(bundle, profileActivity.A0);
                dw2Var.P = new sw8(profileActivity, X1);
                profileActivity.presentFragment(dw2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle j2 = xg4.j(3, "onlySelect", "dialogsType", true);
                    j2.putString("selectAlertString", fg6.M0(2131745303, null));
                    j2.putString("selectAlertStringGroup", fg6.M0(2131745304, null));
                    xl3 xl3Var = new xl3(j2);
                    xl3Var.E2 = profileActivity;
                    profileActivity.presentFragment(xl3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.e1);
                    profileActivity.presentFragment(new dw2(bundle2, profileActivity.A0));
                } else if (i == 5) {
                    TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M0 = fg6.M0(2131751510, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131754088, null);
                        alertDialog$Builder.j(fg6.M0(2131751556, null), new bf8(this, X12, (byte) 13));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        profileActivity.showDialog(wdVar);
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, profileActivity.A0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.V2(false);
                } else if (i == 45) {
                    profileActivity.V2(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new tr8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    nvb nvbVar = profileActivity.A0;
                    dk8 dk8Var = new dk8(this, (byte) 18);
                    Pattern pattern = xj.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        qy0 h = to9.h(1, null, context, false);
                        dy0 dy0Var = h.w0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, n0f.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624176, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(ul.o());
                        textView2.setGravity(17);
                        textView2.setText(fg6.M0(2131751380, null));
                        textView2.setTextSize(1, 20.0f);
                        int i12 = svb.G6;
                        qwb.X(textView2, i12, nvbVar);
                        linearLayout.addView(textView2, n0f.t(-1, -2, 17, 20, 0, 20, 14));
                        ur8 ur8Var = new ur8(context, nvbVar);
                        ur8Var.a.l(fg6.M0(2131751379, null), false);
                        ur8Var.b.setText(fg6.M0(2131751376, null));
                        ur8Var.d.setVisibility(8);
                        ImageView imageView2 = ur8Var.c;
                        imageView2.setImageResource(2131231854);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        qwb.s(imageView2, i12, nvbVar, mode);
                        linearLayout.addView(ur8Var, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        ur8 ur8Var2 = new ur8(context, nvbVar);
                        ur8Var2.a.l(fg6.M0(2131751378, null), false);
                        ur8Var2.b.setText(fg6.M0(2131751375, null));
                        ur8Var2.d.setVisibility(8);
                        ImageView imageView3 = ur8Var2.c;
                        imageView3.setImageResource(2131231886);
                        qwb.s(imageView3, i12, nvbVar, mode);
                        linearLayout.addView(ur8Var2, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        ur8 ur8Var3 = new ur8(context, nvbVar);
                        ur8Var3.a.l(fg6.M0(2131751377, null), false);
                        ur8Var3.b.setText(fg6.M0(2131751374, null));
                        ur8Var3.d.setVisibility(8);
                        ImageView imageView4 = ur8Var3.c;
                        imageView4.setImageResource(2131231795);
                        qwb.s(imageView4, i12, nvbVar, mode);
                        linearLayout.addView(ur8Var3, n0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        g61 g61Var = new g61(nvbVar, context, true);
                        g61Var.setOnClickListener(new t(zArr, dy0Var, (byte) 16));
                        g61Var.f();
                        g61Var.i(fg6.M0(2131751381, null), false, true);
                        linearLayout.addView(g61Var, n0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        h.N = linearLayout;
                        h.show();
                        h.n(new qg2(zArr, dk8Var, (byte) 23));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new jq2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = fg6.J0(1, "DeleteTopics");
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = qh7.s1(i10).j4.f(profileActivity.f1, profileActivity.g1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    wdVar2.U = fg6.a0("DeleteSelectedTopic", null, 2131751456, str2);
                    alertDialog$Builder2.j(fg6.M0(2131751556, null), new td(this) {
                        public final cy8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void r(defpackage.wd r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.ay8.r(wd, int):void");
                        }
                    });
                    alertDialog$Builder2.g(fg6.M0(2131752563, null), new hb8((byte) 10));
                    wdVar2.show();
                    TextView textView3 = (TextView) wdVar2.f(-1);
                    if (textView3 != null) {
                        qwb.X(textView3, svb.q7, null);
                    }
                } else if (i == 24) {
                    oi9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.q1) {
                        profileActivity.presentFragment(r5c.f0(profileActivity.f1, profileActivity.g1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j3 = profileActivity.f1;
                    if (j3 != 0) {
                        bundle3.putLong("chat_id", j3);
                    } else if (profileActivity.s2) {
                        bundle3.putLong("user_id", profileActivity.e1);
                    }
                    za2 za2Var = new za2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.v2;
                    if (chatFull != null) {
                        za2Var.q0(chatFull);
                    } else {
                        za2Var.r0(profileActivity.w2);
                    }
                    profileActivity.presentFragment(za2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X13 != null) {
                        Bundle j4 = xg4.j(2, "onlySelect", "dialogsType", true);
                        j4.putBoolean("resetDelegate", false);
                        j4.putBoolean("closeFragment", false);
                        xl3 xl3Var2 = new xl3(j4);
                        xl3Var2.E2 = new db8(this, X13, xl3Var2, (byte) 3);
                        profileActivity.presentFragment(xl3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.g3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.E2 != null) {
                            j = ai3.E(encryptedChat.id);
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
                        yw6 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = yw6.U1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        if4.g(e, true);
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
                                wh2 wh2Var = new wh2(bundle4);
                                wh2Var.B0(profileActivity.v2);
                                profileActivity.presentFragment(wh2Var);
                                return;
                            } else if (i == 18) {
                                profileActivity.j3();
                                return;
                            } else if (i == 19) {
                                profileActivity.presentFragment(l9b.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                                return;
                            } else if (i == 22) {
                                profileActivity.m3();
                                return;
                            } else if (i == 38) {
                                profileActivity.d3();
                                return;
                            } else if (i == 48) {
                                e2d e2dVar = new e2d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                                e2dVar.g0 = true;
                                profileActivity.presentFragment(e2dVar);
                                return;
                            } else if (i == 39) {
                                Bundle j6 = ez6.j(2, "type");
                                j6.putLong("dialog_id", -profileActivity.f1);
                                vq6 vq6Var = new vq6(j6, null);
                                vq6Var.c = profileActivity.v2;
                                profileActivity.presentFragment(vq6Var);
                                return;
                            } else if (i == 20) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                String M02 = fg6.M0(2131754063, null);
                                wd wdVar3 = alertDialog$Builder3.a;
                                wdVar3.S = M02;
                                wdVar3.U = fg6.M0(2131754064, null);
                                alertDialog$Builder3.j(fg6.M0(2131744514, null), new td(this) {
                                    public final cy8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void r(defpackage.wd r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay8.r(wd, int):void");
                                    }
                                });
                                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                                profileActivity.showDialog(wdVar3);
                                return;
                            } else if (i == 44) {
                                i9 = ((e) profileActivity).currentAccount;
                                av0.l(i9, profileActivity.e1);
                                return;
                            } else if (i == 21) {
                                if (profileActivity.getParentActivity() != null) {
                                    if ((Build.VERSION.SDK_INT <= 28 || j21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                        return;
                                    }
                                    hx8 hx8Var = profileActivity.o0;
                                    sr5 D = hx8Var.D(hx8Var.getRealPosition());
                                    if (D != null) {
                                        if (D.p == 2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i8 = ((e) profileActivity).currentAccount;
                                        df4.H(i8);
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                        if (z) {
                                            str3 = "mp4";
                                        }
                                        File L = df4.L(tL_fileLocationToBeDeprecated2, str3, true, true);
                                        if (z && !L.exists()) {
                                            L = new File(df4.A(0), df4.s("mp4", D.f));
                                        }
                                        if (L.exists()) {
                                            MediaController.g0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new ua((byte) 5, this, z));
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
                                wa8 wa8Var = new wa8();
                                wa8Var.I = profileActivity;
                                profileActivity.presentFragment(wa8Var);
                                return;
                            } else if (i == 42) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (ul.g(profileActivity.getMessagesController().P2 + "/" + ijc.p(X14))) {
                                    h41.b0(profileActivity).k(false).j();
                                    return;
                                }
                                return;
                            } else if (i == 43) {
                                profileActivity.presentFragment(new cg1(null));
                                return;
                            } else if (i == 31) {
                                profileActivity.presentFragment(new e(null));
                                return;
                            } else if (i == 33) {
                                int realPosition = profileActivity.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity.o0.F(realPosition);
                                if (F != null) {
                                    hx8 hx8Var2 = profileActivity.o0;
                                    ArrayList arrayList = hx8Var2.c1;
                                    ArrayList arrayList2 = hx8Var2.b1;
                                    ArrayList arrayList3 = hx8Var2.a1;
                                    ArrayList arrayList4 = hx8Var2.Z0;
                                    ArrayList arrayList5 = hx8Var2.X0;
                                    ArrayList arrayList6 = hx8Var2.V0;
                                    ArrayList arrayList7 = hx8Var2.Y0;
                                    ArrayList arrayList8 = hx8Var2.W0;
                                    zg7 zg7Var = hx8Var2.T0;
                                    if (zg7Var != null) {
                                        zg7Var.c(realPosition);
                                    } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                        hx8Var2.d1++;
                                        arrayList8.remove(realPosition);
                                        arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                        arrayList6.remove(realPosition);
                                        arrayList6.add(0, (String) arrayList6.get(realPosition));
                                        ArrayList arrayList9 = hx8Var2.U0;
                                        arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                        arrayList5.remove(realPosition);
                                        arrayList5.add(0, (sr5) arrayList5.get(realPosition));
                                        arrayList7.remove(realPosition);
                                        arrayList7.add(0, (sr5) arrayList7.get(realPosition));
                                        arrayList4.remove(realPosition);
                                        arrayList4.add(0, (sr5) arrayList4.get(realPosition));
                                        arrayList3.remove(realPosition);
                                        arrayList3.add(0, (flc) arrayList3.get(realPosition));
                                        arrayList2.remove(realPosition);
                                        arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                        arrayList.remove(realPosition);
                                        arrayList.add(0, (Float) arrayList.get(realPosition));
                                        hx8Var2.Q0 = (sr5) arrayList7.get(0);
                                    }
                                    TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = F.id;
                                    tL_inputPhoto.access_hash = F.access_hash;
                                    tL_inputPhoto.file_reference = F.file_reference;
                                    uic userConfig = profileActivity.getUserConfig();
                                    profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ju8(this, userConfig, F, (byte) 5));
                                    UndoView undoView = profileActivity.M;
                                    long j7 = profileActivity.e1;
                                    if (F.video_sizes.isEmpty()) {
                                        num = null;
                                    } else {
                                        num = 1;
                                    }
                                    undoView.m(j7, num, 22);
                                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                                    TLRPC.PhotoSize x = df4.x(F.sizes, 800, false, null, false);
                                    if (X15 != null) {
                                        TLRPC.PhotoSize x2 = df4.x(F.sizes, 90, false, null, false);
                                        TLRPC.UserProfilePhoto userProfilePhoto = X15.photo;
                                        userProfilePhoto.photo_id = F.id;
                                        userProfilePhoto.photo_small = x2.location;
                                        userProfilePhoto.photo_big = x.location;
                                        userConfig.v(X15);
                                        userConfig.u(true);
                                        i7 = ((e) profileActivity).currentAccount;
                                        yt7.f(i7).k(yt7.l0, new Object[0]);
                                        profileActivity.o4(true);
                                    }
                                    hx8 hx8Var3 = profileActivity.o0;
                                    hx8Var3.E0.g();
                                    hx8Var3.L();
                                    return;
                                }
                                return;
                            } else if (i == 34) {
                                i3 = ((e) profileActivity).currentAccount;
                                if (qh7.s1(i3).x2()) {
                                    i6 = ((e) profileActivity).currentAccount;
                                    i5.b(i6);
                                    return;
                                }
                                int realPosition2 = profileActivity.o0.getRealPosition();
                                sr5 D2 = profileActivity.o0.D(realPosition2);
                                if (D2 != null) {
                                    i4 = ((e) profileActivity).currentAccount;
                                    df4.H(i4);
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    File L2 = df4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                    if (D2.p == 2) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        sr5 G = profileActivity.o0.G(realPosition2);
                                        i5 = ((e) profileActivity).currentAccount;
                                        df4.H(i5);
                                        if (G == null) {
                                            tL_fileLocationToBeDeprecated = null;
                                        } else {
                                            tL_fileLocationToBeDeprecated = G.f;
                                        }
                                        str = df4.L(tL_fileLocationToBeDeprecated, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                    } else {
                                        str = null;
                                    }
                                    profileActivity.r0.p(L2.getAbsolutePath(), str, z2);
                                    return;
                                }
                                return;
                            } else if (i == 35) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                                hx8 hx8Var4 = profileActivity.o0;
                                sr5 D3 = hx8Var4.D(hx8Var4.getRealPosition());
                                if (D3 != null) {
                                    byte b = D3.p;
                                    wd wdVar4 = alertDialog$Builder4.a;
                                    if (b == 2) {
                                        r6 = 0;
                                        wdVar4.S = fg6.M0(2131754068, null);
                                        wdVar4.U = fg6.M0(2131754070, null);
                                    } else {
                                        r6 = 0;
                                        wdVar4.S = fg6.M0(2131754079, null);
                                        wdVar4.U = fg6.M0(2131754081, null);
                                    }
                                    alertDialog$Builder4.j(fg6.M0(2131751556, r6), new td(this) {
                                        public final cy8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void r(defpackage.wd r13, int r14) {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.ay8.r(wd, int):void");
                                        }
                                    });
                                    alertDialog$Builder4.g(fg6.M0(2131752563, r6), r6);
                                    profileActivity.showDialog(wdVar4);
                                    TextView textView4 = (TextView) wdVar4.f(-1);
                                    if (textView4 != null) {
                                        qwb.X(textView4, svb.q7, profileActivity.A0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else if (i == 36) {
                                profileActivity.i3();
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
                    profileActivity.c3(z2);
                }
            }
        }
    }
}
