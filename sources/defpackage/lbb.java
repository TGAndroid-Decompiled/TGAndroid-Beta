package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class lbb implements jhb {
    public final tb9 a;
    public final ew8 b;
    public final int[] c;
    public final boolean d;
    public kbb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public lbb(tb9 tb9Var, boolean z) {
        this.c = new int[2];
        this.a = tb9Var;
        this.d = z;
        this.b = null;
    }

    public static lbb a(tb9 tb9Var) {
        return new lbb(tb9Var, false);
    }

    @Override
    public final void C(long j, int i, fa8 fa8Var) {
        ArrayList arrayList;
        int i2 = 0;
        tb9 tb9Var = this.a;
        if (tb9Var != null) {
            if (tb9Var.getParent() instanceof uh3) {
                uh3 uh3Var = (uh3) tb9Var.getParent();
                if (uh3Var.k(j)) {
                    uh3Var.c0.add(fa8Var);
                    return;
                } else {
                    fa8Var.run();
                    return;
                }
            } else if (tb9Var.getParent() instanceof u8a) {
                u8a u8aVar = (u8a) tb9Var.getParent();
                rf4 rf4Var = u8aVar.y;
                q8a q8aVar = u8aVar.x;
                if (q8aVar != null && (arrayList = q8aVar.c) != null && rf4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            n8a n8aVar = (n8a) arrayList.get(i2);
                            if (n8aVar != null) {
                                TL_stories.StoryReaction storyReaction = n8aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && bh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = rf4Var.K0();
                        int M0 = rf4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            rf4Var.g1(i2, gl.M(60.0f));
                            tb9Var.post(fa8Var);
                            return;
                        }
                    }
                }
                fa8Var.run();
                return;
            }
        }
        if (this.d) {
            dbb O1 = fg7.s1(bgc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            nr7.f(O1.a).k(nr7.y5, new Object[0]);
        }
        fa8Var.run();
    }

    public final void b(khb khbVar) {
        View view = khbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof jbb) {
            int[] iArr = this.c;
            ((jbb) view).b(iArr);
            khbVar.h = iArr[0];
            khbVar.i = iArr[1] - this.s;
        } else if (view instanceof dm0) {
            khbVar.h = ((dm0) view).f3;
            khbVar.i = (view.getMeasuredHeight() - khbVar.g.getPaddingBottom()) - this.s;
        } else {
            khbVar.h = view.getPaddingTop();
            khbVar.i = (khbVar.g.getMeasuredHeight() - khbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        kbb kbbVar = this.e;
        if (kbbVar != null) {
            kbbVar.j(z);
        }
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, khb khbVar) {
        uh3 uh3Var;
        ViewGroup viewGroup;
        boolean z;
        hhb hhbVar = null;
        khbVar.a = null;
        khbVar.b = null;
        khbVar.c = null;
        khbVar.e = null;
        tb9 tb9Var = this.a;
        if (tb9Var != null && (tb9Var.getParent() instanceof uh3)) {
            uh3Var = (uh3) tb9Var.getParent();
        } else {
            uh3Var = null;
        }
        if (uh3Var != null && !uh3Var.g()) {
            viewGroup = uh3Var.r;
        } else {
            viewGroup = tb9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof th3) {
                    th3 th3Var = (th3) childAt;
                    if (th3Var.F == j) {
                        khbVar.a = childAt;
                        khbVar.b = th3Var.r;
                        khbVar.m = th3Var.P;
                        khbVar.d = th3Var.S;
                        uh3 uh3Var2 = (uh3) th3Var.getParent().getParent();
                        khbVar.g = uh3Var2;
                        khbVar.i = 0.0f;
                        khbVar.h = 0.0f;
                        khbVar.k = 1.0f;
                        if (th3Var.H && uh3Var2.g()) {
                            khbVar.f = new cla(new Path(), (byte) 18);
                            return true;
                        }
                        khbVar.f = hhbVar;
                        return true;
                    }
                } else if (childAt instanceof tg3) {
                    tg3 tg3Var = (tg3) childAt;
                    ImageReceiver imageReceiver = tg3Var.Z1;
                    lg3 lg3Var = tg3Var.v0;
                    int i5 = (tg3Var.getDialogId() > j ? 1 : (tg3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && tg3Var.V())) {
                        khbVar.a = childAt;
                        khbVar.m = lg3Var;
                        khbVar.b = imageReceiver;
                        khbVar.g = (View) tg3Var.getParent();
                        if (z2) {
                            khbVar.l = imageReceiver;
                            boolean z3 = lg3Var.w;
                        }
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject().e1() == i) {
                        khbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            khbVar.c = yc2Var.T7;
                        } else {
                            khbVar.c = yc2Var.getPhotoImage();
                        }
                        khbVar.g = (View) yc2Var.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (rl1Var.getMessageObject().e1() == i) {
                        khbVar.a = childAt;
                        if (rl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            khbVar.b = rl1Var.getPhotoImage();
                        } else {
                            khbVar.c = rl1Var.getPhotoImage();
                        }
                        khbVar.g = (View) rl1Var.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if ((childAt instanceof ioa) && tb9Var != null) {
                    ioa ioaVar = (ioa) childAt;
                    a87 messageObject = ioaVar.getMessageObject();
                    if ((ioaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        ab9 fastScroll = tb9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        khbVar.a = childAt;
                        khbVar.c = ioaVar.c;
                        khbVar.e = new x88(ioaVar, fastScroll, iArr, (byte) 15);
                        khbVar.g = (View) ioaVar.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof yfc) {
                    yfc yfcVar = (yfc) childAt;
                    if (yfcVar.getDialogId() == j) {
                        wb0 wb0Var = yfcVar.a;
                        khbVar.a = wb0Var;
                        khbVar.m = yfcVar.U;
                        khbVar.b = wb0Var.getImageReceiver();
                        khbVar.g = (View) yfcVar.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof u79) {
                    u79 u79Var = (u79) childAt;
                    ne0 ne0Var = u79Var.h;
                    if (u79Var.E != j) {
                        continue;
                    } else {
                        if (ne0Var != null && ne0Var.getImageReceiver() != null && ne0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (u79Var.n == i2 && z) {
                            khbVar.a = ne0Var;
                            khbVar.c = ne0Var.getImageReceiver();
                            khbVar.g = (View) u79Var.getParent();
                            float alphaInternal = u79Var.getAlphaInternal() * u79Var.getAlpha();
                            khbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                khbVar.j = paint;
                                paint.setColor(ctb.v0(ctb.h5, u79Var.getResourcesProvider()));
                            }
                            b(khbVar);
                            return true;
                        } else if (!z) {
                            t79 t79Var = u79Var.c;
                            khbVar.a = t79Var;
                            khbVar.m = u79Var.F;
                            khbVar.b = t79Var.getImageReceiver();
                            khbVar.g = (View) u79Var.getParent();
                            float alphaInternal2 = u79Var.getAlphaInternal() * u79Var.getAlpha();
                            khbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                khbVar.j = paint2;
                                paint2.setColor(ctb.v0(ctb.h5, u79Var.getResourcesProvider()));
                            }
                            b(khbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof tz8) {
                    tz8 tz8Var = (tz8) childAt;
                    if (tz8Var.getDialogId() == j) {
                        khbVar.a = tz8Var;
                        khbVar.m = tz8Var.w0;
                        khbVar.b = tz8Var.r;
                        khbVar.g = (View) tz8Var.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof y6b) {
                    y6b y6bVar = (y6b) childAt;
                    if (y6bVar.getPostInfo().b() == i2) {
                        khbVar.a = y6bVar.getImageView();
                        khbVar.m = y6bVar.getStoryAvatarParams();
                        khbVar.c = y6bVar.getImageView().getImageReceiver();
                        khbVar.g = (View) y6bVar.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else if (childAt instanceof sm6) {
                    sm6 sm6Var = (sm6) childAt;
                    if (sm6Var.getStoryItem() != null && sm6Var.getStoryItem().dialogId == j && sm6Var.getStoryItem().messageId == i) {
                        khbVar.a = sm6Var.getAvatarImageView();
                        khbVar.m = sm6Var.getStoryAvatarParams();
                        khbVar.b = sm6Var.getAvatarImageView().getImageReceiver();
                        khbVar.g = (View) sm6Var.getParent();
                        khbVar.k = 1.0f;
                        b(khbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                hhbVar = null;
            }
        }
        return false;
    }

    public lbb(ew8 ew8Var) {
        this.c = new int[2];
        this.b = ew8Var;
        this.a = null;
    }
}
