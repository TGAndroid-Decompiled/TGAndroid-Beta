package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class ibb implements ghb {
    public final qb9 a;
    public final bw8 b;
    public final int[] c;
    public final boolean d;
    public hbb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public ibb(qb9 qb9Var, boolean z) {
        this.c = new int[2];
        this.a = qb9Var;
        this.d = z;
        this.b = null;
    }

    public static ibb a(qb9 qb9Var) {
        return new ibb(qb9Var, false);
    }

    @Override
    public final void C(long j, int i, ca8 ca8Var) {
        ArrayList arrayList;
        int i2 = 0;
        qb9 qb9Var = this.a;
        if (qb9Var != null) {
            if (qb9Var.getParent() instanceof uh3) {
                uh3 uh3Var = (uh3) qb9Var.getParent();
                if (uh3Var.k(j)) {
                    uh3Var.c0.add(ca8Var);
                    return;
                } else {
                    ca8Var.run();
                    return;
                }
            } else if (qb9Var.getParent() instanceof r8a) {
                r8a r8aVar = (r8a) qb9Var.getParent();
                qf4 qf4Var = r8aVar.y;
                n8a n8aVar = r8aVar.x;
                if (n8aVar != null && (arrayList = n8aVar.c) != null && qf4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            k8a k8aVar = (k8a) arrayList.get(i2);
                            if (k8aVar != null) {
                                TL_stories.StoryReaction storyReaction = k8aVar.c;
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
                        int K0 = qf4Var.K0();
                        int M0 = qf4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            qf4Var.g1(i2, gl.M(60.0f));
                            qb9Var.post(ca8Var);
                            return;
                        }
                    }
                }
                ca8Var.run();
                return;
            }
        }
        if (this.d) {
            abb O1 = fg7.s1(yfc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            kr7.f(O1.a).k(kr7.y5, new Object[0]);
        }
        ca8Var.run();
    }

    public final void b(hhb hhbVar) {
        View view = hhbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof gbb) {
            int[] iArr = this.c;
            ((gbb) view).b(iArr);
            hhbVar.h = iArr[0];
            hhbVar.i = iArr[1] - this.s;
        } else if (view instanceof dm0) {
            hhbVar.h = ((dm0) view).f3;
            hhbVar.i = (view.getMeasuredHeight() - hhbVar.g.getPaddingBottom()) - this.s;
        } else {
            hhbVar.h = view.getPaddingTop();
            hhbVar.i = (hhbVar.g.getMeasuredHeight() - hhbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        hbb hbbVar = this.e;
        if (hbbVar != null) {
            hbbVar.j(z);
        }
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, hhb hhbVar) {
        uh3 uh3Var;
        ViewGroup viewGroup;
        boolean z;
        ehb ehbVar = null;
        hhbVar.a = null;
        hhbVar.b = null;
        hhbVar.c = null;
        hhbVar.e = null;
        qb9 qb9Var = this.a;
        if (qb9Var != null && (qb9Var.getParent() instanceof uh3)) {
            uh3Var = (uh3) qb9Var.getParent();
        } else {
            uh3Var = null;
        }
        if (uh3Var != null && !uh3Var.g()) {
            viewGroup = uh3Var.r;
        } else {
            viewGroup = qb9Var;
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
                        hhbVar.a = childAt;
                        hhbVar.b = th3Var.r;
                        hhbVar.m = th3Var.P;
                        hhbVar.d = th3Var.S;
                        uh3 uh3Var2 = (uh3) th3Var.getParent().getParent();
                        hhbVar.g = uh3Var2;
                        hhbVar.i = 0.0f;
                        hhbVar.h = 0.0f;
                        hhbVar.k = 1.0f;
                        if (th3Var.H && uh3Var2.g()) {
                            hhbVar.f = new zka(new Path(), (byte) 18);
                            return true;
                        }
                        hhbVar.f = ehbVar;
                        return true;
                    }
                } else if (childAt instanceof tg3) {
                    tg3 tg3Var = (tg3) childAt;
                    ImageReceiver imageReceiver = tg3Var.Z1;
                    lg3 lg3Var = tg3Var.v0;
                    int i5 = (tg3Var.getDialogId() > j ? 1 : (tg3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && tg3Var.V())) {
                        hhbVar.a = childAt;
                        hhbVar.m = lg3Var;
                        hhbVar.b = imageReceiver;
                        hhbVar.g = (View) tg3Var.getParent();
                        if (z2) {
                            hhbVar.l = imageReceiver;
                            boolean z3 = lg3Var.w;
                        }
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject().e1() == i) {
                        hhbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            hhbVar.c = yc2Var.T7;
                        } else {
                            hhbVar.c = yc2Var.getPhotoImage();
                        }
                        hhbVar.g = (View) yc2Var.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (rl1Var.getMessageObject().e1() == i) {
                        hhbVar.a = childAt;
                        if (rl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            hhbVar.b = rl1Var.getPhotoImage();
                        } else {
                            hhbVar.c = rl1Var.getPhotoImage();
                        }
                        hhbVar.g = (View) rl1Var.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if ((childAt instanceof foa) && qb9Var != null) {
                    foa foaVar = (foa) childAt;
                    z77 messageObject = foaVar.getMessageObject();
                    if ((foaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        xa9 fastScroll = qb9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        hhbVar.a = childAt;
                        hhbVar.c = foaVar.c;
                        hhbVar.e = new u88(foaVar, fastScroll, iArr, (byte) 15);
                        hhbVar.g = (View) foaVar.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof vfc) {
                    vfc vfcVar = (vfc) childAt;
                    if (vfcVar.getDialogId() == j) {
                        wb0 wb0Var = vfcVar.a;
                        hhbVar.a = wb0Var;
                        hhbVar.m = vfcVar.U;
                        hhbVar.b = wb0Var.getImageReceiver();
                        hhbVar.g = (View) vfcVar.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof r79) {
                    r79 r79Var = (r79) childAt;
                    ne0 ne0Var = r79Var.h;
                    if (r79Var.E != j) {
                        continue;
                    } else {
                        if (ne0Var != null && ne0Var.getImageReceiver() != null && ne0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (r79Var.n == i2 && z) {
                            hhbVar.a = ne0Var;
                            hhbVar.c = ne0Var.getImageReceiver();
                            hhbVar.g = (View) r79Var.getParent();
                            float alphaInternal = r79Var.getAlphaInternal() * r79Var.getAlpha();
                            hhbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                hhbVar.j = paint;
                                paint.setColor(zsb.v0(zsb.h5, r79Var.getResourcesProvider()));
                            }
                            b(hhbVar);
                            return true;
                        } else if (!z) {
                            q79 q79Var = r79Var.c;
                            hhbVar.a = q79Var;
                            hhbVar.m = r79Var.F;
                            hhbVar.b = q79Var.getImageReceiver();
                            hhbVar.g = (View) r79Var.getParent();
                            float alphaInternal2 = r79Var.getAlphaInternal() * r79Var.getAlpha();
                            hhbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                hhbVar.j = paint2;
                                paint2.setColor(zsb.v0(zsb.h5, r79Var.getResourcesProvider()));
                            }
                            b(hhbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof qz8) {
                    qz8 qz8Var = (qz8) childAt;
                    if (qz8Var.getDialogId() == j) {
                        hhbVar.a = qz8Var;
                        hhbVar.m = qz8Var.w0;
                        hhbVar.b = qz8Var.r;
                        hhbVar.g = (View) qz8Var.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof v6b) {
                    v6b v6bVar = (v6b) childAt;
                    if (v6bVar.getPostInfo().b() == i2) {
                        hhbVar.a = v6bVar.getImageView();
                        hhbVar.m = v6bVar.getStoryAvatarParams();
                        hhbVar.c = v6bVar.getImageView().getImageReceiver();
                        hhbVar.g = (View) v6bVar.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else if (childAt instanceof rm6) {
                    rm6 rm6Var = (rm6) childAt;
                    if (rm6Var.getStoryItem() != null && rm6Var.getStoryItem().dialogId == j && rm6Var.getStoryItem().messageId == i) {
                        hhbVar.a = rm6Var.getAvatarImageView();
                        hhbVar.m = rm6Var.getStoryAvatarParams();
                        hhbVar.b = rm6Var.getAvatarImageView().getImageReceiver();
                        hhbVar.g = (View) rm6Var.getParent();
                        hhbVar.k = 1.0f;
                        b(hhbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                ehbVar = null;
            }
        }
        return false;
    }

    public ibb(bw8 bw8Var) {
        this.c = new int[2];
        this.b = bw8Var;
        this.a = null;
    }
}
