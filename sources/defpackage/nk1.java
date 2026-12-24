package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nk1 extends to9 {
    public final al1 c;

    public nk1(al1 al1Var) {
        this.c = al1Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        al1 al1Var = this.c;
        if (i == al1Var.W) {
            return 0;
        }
        if (i == al1Var.a0) {
            return 2;
        }
        if (i == al1Var.d0) {
            return 1;
        }
        if (i == al1Var.X) {
            return 3;
        }
        if (i == al1Var.f0) {
            return 4;
        }
        if (i != al1Var.Y && i != al1Var.g0 && i != al1Var.j0 && i != al1Var.l0 && i != al1Var.n0) {
            if (i != al1Var.b0 && i != al1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        al1 al1Var = this.c;
        long j = al1Var.a;
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                s5c s5cVar = (s5c) view;
                                s5cVar.setFixedSize(0);
                                if (i == al1Var.e0) {
                                    s5cVar.setFixedSize(12);
                                    s5cVar.setText("");
                                    return;
                                } else if (i == al1Var.Z) {
                                    s5cVar.setText(xo6.M0(2131752235, null));
                                    return;
                                } else if (i == al1Var.c0) {
                                    s5cVar.setText(xo6.M0(al1Var.Z0(), null));
                                    return;
                                } else if (i == al1Var.h0) {
                                    s5cVar.setText(xo6.M0(al1Var.W0(), null));
                                    return;
                                } else if (i == al1Var.k0) {
                                    s5cVar.setText(xo6.M0(al1Var.Q0(), null));
                                    return;
                                } else if (i == al1Var.m0) {
                                    s5cVar.setText(xo6.M0(al1Var.M0(), null));
                                    return;
                                } else if (i == al1Var.o0) {
                                    s5cVar.setText(xo6.M0(al1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    s5cVar.setText("");
                                    s5cVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ok1 ok1Var = (ok1) view;
                        ok1Var.e = false;
                        p5b p5bVar = ok1Var.a;
                        ok1Var.setWillNotDraw(true);
                        if (i == al1Var.Y) {
                            i6 = ((e) al1Var).currentAccount;
                            ok1Var.a(i6, al1Var.f, true);
                            p5bVar.l(xo6.M0(2131752234, null), false);
                            if (al1Var.b < al1Var.getMessagesController().r4.k2.f()) {
                                ok1Var.e(al1Var.getMessagesController().r4.k2.f());
                            } else {
                                ok1Var.e(0);
                            }
                            ok1Var.c(al1Var.n, false, false);
                            return;
                        } else if (i == al1Var.g0) {
                            i5 = ((e) al1Var).currentAccount;
                            ok1Var.a(i5, al1Var.s, false);
                            p5bVar.l(xo6.M0(2131752248, null), false);
                            if (al1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ok1Var.e = z;
                            ok1Var.setWillNotDraw(!z);
                            if (al1Var.b < al1Var.V0()) {
                                ok1Var.e(al1Var.V0());
                            } else {
                                ok1Var.e(0);
                            }
                            ok1Var.c(al1Var.x, false, false);
                            return;
                        } else if (i == al1Var.j0) {
                            i4 = ((e) al1Var).currentAccount;
                            ok1Var.a(i4, al1Var.s, false);
                            p5bVar.l(xo6.M0(al1Var.S0(), null), false);
                            if (al1Var.b < al1Var.R0()) {
                                ok1Var.e(al1Var.R0());
                            } else {
                                ok1Var.e(0);
                            }
                            ok1Var.c(km3.f(al1Var.H), km3.A(al1Var.H), false);
                            return;
                        } else if (i == al1Var.l0) {
                            i3 = ((e) al1Var).currentAccount;
                            ok1Var.a(i3, al1Var.s, false);
                            p5bVar.l(xo6.M0(al1Var.N0(), null), false);
                            if (al1Var.b < al1Var.T0()) {
                                ok1Var.e(al1Var.T0());
                            } else {
                                ok1Var.e(0);
                            }
                            TLRPC.ChatFull O0 = al1Var.getMessagesController().O0(-j);
                            if (O0 != null && (stickerSet2 = O0.emojiset) != null) {
                                ok1Var.c(al1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                ok1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == al1Var.n0) {
                            p5bVar.l(xo6.M0(al1Var.Y0(), null), false);
                            ok1Var.e(0);
                            TLRPC.ChatFull O02 = al1Var.getMessagesController().O0(-j);
                            if (O02 != null && (stickerSet = O02.stickerset) != null) {
                                ok1Var.d(al1Var.O0(stickerSet));
                                return;
                            } else {
                                ok1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    c5c c5cVar = (c5c) view;
                    if (i == al1Var.i0) {
                        c5cVar.k(xo6.M0(2131752253, null), false);
                        return;
                    }
                    c5cVar.k(xo6.M0(al1Var.b1(), null), false);
                    if (al1Var.b < al1Var.L0()) {
                        c5cVar.j(al1Var.L0());
                        return;
                    } else {
                        c5cVar.j(0);
                        return;
                    }
                }
                ((zk8) view).a(al1Var.s, false);
                return;
            }
            ((rk1) view).a(al1Var.f, false);
            return;
        }
        tk1 tk1Var = (tk1) view;
        ik8 ik8Var = tk1Var.a;
        sk1 sk1Var = tk1Var.b;
        i2 = ((e) al1Var).currentAccount;
        ik8Var.b(i2, al1Var.s, false);
        sk1Var.b(al1Var.s, false);
        sk1Var.d(al1Var.x, false, false);
        sk1Var.setForum(al1Var.d1());
        sk1Var.e(km3.f(al1Var.H), false, false);
        sk1Var.a(al1Var.f);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        int i2;
        h8c h8cVar4;
        int i3;
        h8c h8cVar5;
        yk1 yk1Var;
        h8c h8cVar6;
        int i4;
        h8c h8cVar7;
        hx5 hx5Var;
        h8c h8cVar8;
        int i5;
        al1 al1Var = this.c;
        if (i == 0) {
            Activity parentActivity = al1Var.getParentActivity();
            hx5Var = ((e) al1Var).parentLayout;
            int U0 = al1Var.U0();
            long j = al1Var.a;
            h8cVar8 = ((e) al1Var).resourceProvider;
            mbc mbcVar = new mbc(parentActivity, hx5Var, U0, j, h8cVar8);
            mbcVar.L = true;
            mbcVar.setImportantForAccessibility(4);
            mbcVar.y = al1Var;
            Drawable drawable = al1Var.L;
            i5 = ((e) al1Var).currentAccount;
            Drawable e = s39.e(drawable, i5, al1Var.J, al1Var.N);
            al1Var.L = e;
            mbcVar.setOverrideBackground(e);
            yk1Var = mbcVar;
        } else if (i == 2) {
            Activity parentActivity2 = al1Var.getParentActivity();
            i4 = ((e) al1Var).currentAccount;
            h8cVar7 = ((e) al1Var).resourceProvider;
            yk1 yk1Var2 = new yk1(i4, h8cVar7, parentActivity2);
            yk1Var2.setWithRemovedStub(true);
            String h = oj2.h(al1Var.J);
            if (h == null && al1Var.J == null && al1Var.K != null) {
                h = "❌";
            }
            yk1Var2.a(h, false);
            yk1Var2.setGalleryWallpaper(al1Var.K);
            yk1Var2.setOnEmoticonSelected(new kyc(this) {
                public final nk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    nk1 nk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            al1 al1Var2 = nk1Var.c;
                            if (str == null) {
                                al1Var2.J = al1Var2.K;
                            } else if (str.equals("❌")) {
                                al1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                al1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                al1Var2.J.settings.emoticon = str;
                            }
                            al1Var2.m1(true);
                            al1Var2.p1(true);
                            return;
                        default:
                            al1 al1Var3 = nk1Var.c;
                            al1Var3.s = ((Integer) obj).intValue();
                            if (al1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                al1Var3.H = null;
                            }
                            al1Var3.m1(true);
                            al1Var3.q1();
                            al1Var3.o1(true);
                            return;
                    }
                }
            });
            yk1Var = yk1Var2;
        } else if (i == 5) {
            yk1Var = new c5c(al1Var.getParentActivity(), al1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = al1Var.getParentActivity();
            h8cVar6 = ((e) al1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = h8cVar6;
            p5b p5bVar = new p5b(parentActivity3);
            frameLayout.a = p5bVar;
            p5bVar.setTextSize(16);
            n9c.W(p5bVar, l8c.A6, h8cVar6);
            frameLayout.addView(p5bVar, mgf.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new pn(cn.M(24.0f), 13, frameLayout, false);
            yk1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = al1Var.getParentActivity();
            i3 = ((e) al1Var).currentAccount;
            h8cVar5 = ((e) al1Var).resourceProvider;
            rk1 rk1Var = new rk1(i3, h8cVar5, parentActivity4);
            rk1Var.b.setOnItemClickListener(new k0(this, rk1Var, (byte) 6));
            yk1Var = rk1Var;
        } else if (i == 4) {
            Activity parentActivity5 = al1Var.getParentActivity();
            i2 = ((e) al1Var).currentAccount;
            h8cVar4 = ((e) al1Var).resourceProvider;
            zk8 zk8Var = new zk8(0, i2, h8cVar4, parentActivity5);
            zk8Var.setDivider(false);
            zk8Var.setOnColorClick(new kyc(this) {
                public final nk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    nk1 nk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            al1 al1Var2 = nk1Var.c;
                            if (str == null) {
                                al1Var2.J = al1Var2.K;
                            } else if (str.equals("❌")) {
                                al1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                al1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                al1Var2.J.settings.emoticon = str;
                            }
                            al1Var2.m1(true);
                            al1Var2.p1(true);
                            return;
                        default:
                            al1 al1Var3 = nk1Var.c;
                            al1Var3.s = ((Integer) obj).intValue();
                            if (al1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                al1Var3.H = null;
                            }
                            al1Var3.m1(true);
                            al1Var3.q1();
                            al1Var3.o1(true);
                            return;
                    }
                }
            });
            yk1Var = zk8Var;
        } else if (i == 1) {
            FrameLayout tk1Var = new tk1(al1Var, al1Var.getParentActivity());
            yk1Var = tk1Var;
            if (al1Var.d) {
                tk1Var.setTag(-33024);
                yk1Var = tk1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = al1Var.getParentActivity();
            h8cVar3 = ((e) al1Var).resourceProvider;
            yk1Var = new xr5(parentActivity6, h8cVar3);
        } else if (i == 9) {
            Activity parentActivity7 = al1Var.getParentActivity();
            h8cVar2 = ((e) al1Var).resourceProvider;
            yk1Var = new kk8(h8cVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = al1Var.getParentActivity();
            h8cVar = ((e) al1Var).resourceProvider;
            pt4 pt4Var = new pt4(parentActivity8, h8cVar);
            pt4Var.setIsSingleCell(true);
            pt4Var.setViewType(35);
            yk1Var = pt4Var;
        } else {
            yk1Var = new s5c(al1Var.getParentActivity());
        }
        return new vp9(yk1Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        boolean z = view instanceof tk1;
        al1 al1Var = this.c;
        if (z) {
            sk1 sk1Var = ((tk1) view).b;
            TLRPC.EmojiStatus emojiStatus = al1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                sk1Var.c(fq7.a(emojiStatus), false);
                sk1Var.d(((TLRPC.TL_emojiStatusCollectible) al1Var.H).pattern_document_id, true, false);
            } else {
                sk1Var.b(al1Var.s, false);
                sk1Var.d(al1Var.x, false, false);
            }
            sk1Var.e(km3.f(al1Var.H), km3.A(al1Var.H), false);
            sk1Var.setForum(al1Var.d1());
            sk1Var.a(al1Var.f);
        } else if (view instanceof mbc) {
            ((mbc) view).setOverrideBackground(al1Var.L);
        } else {
            al1.n1(view);
        }
    }
}
