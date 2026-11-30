package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class ar9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final gr9 b;

    public ar9(gr9 gr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                if (gr9Var.A == cameraCaptureSession) {
                    gr9Var.A = null;
                    gr9Var.C = null;
                    gr9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (gr9Var.z == cameraCaptureSession) {
                    gr9Var.z = null;
                    gr9Var.B = null;
                    gr9Var.P = false;
                    gr9Var.j.b("capture session closed");
                    return;
                }
                return;
        }
    }

    @Override
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                gr9 gr9Var = this.b;
                if (gr9Var.k0 && gr9Var.o0 != null && cameraCaptureSession.getDevice() == gr9Var.o0) {
                    gr9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                gr9 gr9Var2 = this.b;
                if (gr9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    gr9 gr9Var3 = this.b;
                    if (device != gr9Var3.y) {
                        gr9Var2 = gr9Var3;
                    } else {
                        if (gr9Var3.z == cameraCaptureSession) {
                            gr9Var3.z = null;
                            gr9Var3.B = null;
                        }
                        if (gr9Var3.U) {
                            gr9 gr9Var4 = this.b;
                            if (gr9Var4.y != null && !gr9Var4.Y) {
                                gr9 gr9Var5 = this.b;
                                if (gr9Var5.k0) {
                                    gr9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (gr9Var5.I == vs9.FPS_60) {
                                    gr9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    gr9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                kr9 kr9Var = gr9Var2.j;
                kr9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        dr9 dr9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    gr9 gr9Var = this.b;
                    if (gr9Var.k0 && gr9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        gr9 gr9Var2 = this.b;
                        CameraDevice cameraDevice = gr9Var2.o0;
                        if (device == cameraDevice && (surface = gr9Var2.u) != null && (dr9Var = gr9Var2.p0) != null) {
                            try {
                                gr9Var2.A = cameraCaptureSession;
                                gr9Var2.C = gr9Var2.u(cameraDevice, surface, dr9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                gr9 gr9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, gr9Var3.r1, gr9Var3.n);
                                gr9 gr9Var4 = this.b;
                                gr9Var4.m0 = true;
                                gr9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + gr9.x(this.b.E0));
                                this.b.n();
                                return;
                            } catch (Exception e) {
                                this.b.y("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    gr9 gr9Var5 = this.b;
                    CameraDevice cameraDevice2 = gr9Var5.y;
                    if (device2 == cameraDevice2) {
                        gr9Var5.z = cameraCaptureSession;
                        try {
                            gr9Var5.F = gr9Var5.G;
                            if (cameraDevice2 != null && gr9Var5.t != null) {
                                gr9Var5.B = gr9Var5.u(cameraDevice2, gr9Var5.t, gr9Var5.g(), true, true);
                                pr9 pr9Var = this.b.v;
                                if (pr9Var != null) {
                                    Handler handler = pr9Var.u;
                                    if (pr9Var.r0 && handler != null) {
                                        handler.post(new mr9(pr9Var, (byte) 0));
                                    }
                                }
                                gr9 gr9Var6 = this.b;
                                if (gr9Var6.k0 && gr9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (gr9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = gr9Var6.z;
                                CaptureRequest.Builder builder = gr9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), gr9Var6.r1, gr9Var6.n);
                                }
                                gr9 gr9Var7 = this.b;
                                if (gr9Var7.k0) {
                                    gr9Var7.l0 = true;
                                }
                                if (!z) {
                                    gr9Var7.W = false;
                                }
                                if (z2) {
                                    gr9Var7.V = false;
                                }
                                gr9Var7.X = z2;
                                kr9 kr9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(gr9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(gr9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + gr9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                kr9Var.b(sb.toString());
                                gr9 gr9Var8 = this.b;
                                gr9Var8.c.post(new vq9(gr9Var8, (byte) 4));
                                gr9 gr9Var9 = this.b;
                                du8 du8Var = gr9Var9.k;
                                ts9 ts9Var = gr9Var9.F;
                                us9 us9Var = gr9Var9.H;
                                vs9 vs9Var = gr9Var9.I;
                                Size size = gr9Var9.q;
                                gr9 gr9Var10 = this.b;
                                ((at9) du8Var.b).i.post(new bu6(du8Var, new cr9(ts9Var, us9Var, vs9Var, size, gr9Var10.N, gr9Var10.E()), z2, (byte) 20));
                                gr9 gr9Var11 = this.b;
                                if (z) {
                                    gr9Var11.n();
                                    return;
                                }
                                ts9 ts9Var2 = gr9Var11.E;
                                gr9 gr9Var12 = this.b;
                                if (ts9Var2 != gr9Var12.F) {
                                    gr9Var12.Y(gr9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            gr9 gr9Var13 = this.b;
                            if (gr9Var13.k0) {
                                gr9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (gr9Var13.I == vs9.FPS_60) {
                                gr9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                gr9Var13.M(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
