package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class qn extends to {
    public final byte b;

    public qn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                rn rnVar = (rn) obj;
                if (rnVar.e != f) {
                    rnVar.e = f;
                    rnVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((yk3) obj).setClipProgress(f);
                return;
            case 5:
                ((a41) obj).setInOutOffset(f);
                return;
            case 6:
                zw1.Td = (int) f;
                return;
            case 7:
                ((bf2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((qg7) obj).d = f;
                return;
            case 9:
                ((x62) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((c79) obj).setCrossfadeProgress(f);
                return;
            case 12:
                ih9 ih9Var = (ih9) obj;
                ih9Var.K = f;
                ih9Var.c();
                ih9Var.invalidateSelf();
                return;
            case 13:
                ih9 ih9Var2 = (ih9) obj;
                ih9Var2.L = f;
                ih9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                tea teaVar = (tea) obj;
                if (teaVar.a != f) {
                    teaVar.a = f;
                    SecretMediaViewer secretMediaViewer = teaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (teaVar.b) {
                        t3b t3bVar = secretMediaViewer.U;
                        t3bVar.setPivotX(t3bVar.getWidth());
                        t3b t3bVar2 = secretMediaViewer.U;
                        t3bVar2.setPivotY(t3bVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        k0d k0dVar = secretMediaViewer.S;
                        if (k0dVar.y != f2) {
                            k0dVar.y = f2;
                            k0dVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (teaVar.c) {
                        teaVar.setTranslationY((1.0f - f) * cm.O(24.0f));
                    }
                    secretMediaViewer.T.setAlpha(f);
                    return;
                }
                return;
            case 17:
                f3c f3cVar = (f3c) obj;
                f3cVar.setAnimationProgress(f);
                f3cVar.invalidate();
                return;
            case 18:
                g3c g3cVar = (g3c) obj;
                g3c.a(g3cVar, f);
                g3cVar.invalidate();
                return;
            case 19:
                e4c e4cVar = (e4c) obj;
                e4c.a(e4cVar, f);
                e4cVar.invalidate();
                return;
            default:
                ((fvc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((rn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((yk3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((a41) obj).inOutOffset);
            case 6:
                return Float.valueOf(zw1.Td);
            case 7:
                return Float.valueOf(((bf2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((qg7) obj).d);
            case 9:
                return Float.valueOf(((x62) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((c79) obj).W);
            case 12:
                return Float.valueOf(((ih9) obj).K);
            case 13:
                return Float.valueOf(((ih9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((tea) obj).a);
            case 17:
                return Float.valueOf(((f3c) obj).s);
            case 18:
                return Float.valueOf(((g3c) obj).h);
            case 19:
                return Float.valueOf(((e4c) obj).f);
            default:
                return Float.valueOf(((fvc) obj).x1);
        }
    }
}
