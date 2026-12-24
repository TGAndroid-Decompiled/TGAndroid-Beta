package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class fy9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final ky9 b;

    public fy9(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                if (ky9Var.A == cameraCaptureSession) {
                    ky9Var.A = null;
                    ky9Var.C = null;
                    ky9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (ky9Var.z == cameraCaptureSession) {
                    ky9Var.z = null;
                    ky9Var.B = null;
                    ky9Var.P = false;
                    ky9Var.j.b("capture session closed");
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
                ky9 ky9Var = this.b;
                if (ky9Var.m0 && ky9Var.q0 != null && cameraCaptureSession.getDevice() == ky9Var.q0) {
                    ky9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                ky9 ky9Var2 = this.b;
                if (ky9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    ky9 ky9Var3 = this.b;
                    if (device != ky9Var3.y) {
                        ky9Var2 = ky9Var3;
                    } else {
                        if (ky9Var3.z == cameraCaptureSession) {
                            ky9Var3.z = null;
                            ky9Var3.B = null;
                        }
                        if (ky9Var3.U) {
                            ky9 ky9Var4 = this.b;
                            if (ky9Var4.y != null && !ky9Var4.Y) {
                                ky9 ky9Var5 = this.b;
                                if (ky9Var5.m0) {
                                    ky9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (ky9Var5.I == xz9.FPS_60) {
                                    ky9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    ky9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                oy9 oy9Var = ky9Var2.j;
                oy9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        iy9 iy9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    ky9 ky9Var = this.b;
                    if (ky9Var.m0 && ky9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        ky9 ky9Var2 = this.b;
                        CameraDevice cameraDevice = ky9Var2.q0;
                        if (device == cameraDevice && (surface = ky9Var2.u) != null && (iy9Var = ky9Var2.r0) != null) {
                            try {
                                ky9Var2.A = cameraCaptureSession;
                                ky9Var2.C = ky9Var2.v(cameraDevice, surface, iy9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                ky9 ky9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, ky9Var3.u1, ky9Var3.n);
                                ky9 ky9Var4 = this.b;
                                ky9Var4.o0 = true;
                                ky9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + ky9.y(this.b.G0));
                                this.b.o();
                                return;
                            } catch (Exception e) {
                                this.b.z("standby request submission failed", e, true);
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
                    ky9 ky9Var5 = this.b;
                    CameraDevice cameraDevice2 = ky9Var5.y;
                    if (device2 == cameraDevice2) {
                        ky9Var5.z = cameraCaptureSession;
                        try {
                            ky9Var5.F = ky9Var5.G;
                            if (cameraDevice2 != null && ky9Var5.t != null) {
                                ky9Var5.B = ky9Var5.v(cameraDevice2, ky9Var5.t, ky9Var5.g(), true, true);
                                ty9 ty9Var = this.b.v;
                                if (ty9Var != null) {
                                    Handler handler = ty9Var.u;
                                    if (ty9Var.r0 && handler != null) {
                                        handler.post(new qy9(ty9Var, (byte) 0));
                                    }
                                }
                                ky9 ky9Var6 = this.b;
                                if (ky9Var6.m0 && ky9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (ky9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = ky9Var6.z;
                                CaptureRequest.Builder builder = ky9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), ky9Var6.u1, ky9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                ky9 ky9Var7 = this.b;
                                if (!z3) {
                                    ky9Var7.n.removeCallbacks(ky9Var7.n1);
                                    ky9 ky9Var8 = this.b;
                                    ky9Var8.n.postDelayed(ky9Var8.n1, 2000L);
                                } else {
                                    ky9Var7.W();
                                }
                                ky9 ky9Var9 = this.b;
                                if (ky9Var9.m0) {
                                    ky9Var9.n0 = true;
                                }
                                if (!z) {
                                    ky9Var9.W = false;
                                }
                                if (z2) {
                                    ky9Var9.V = false;
                                }
                                ky9Var9.X = z2;
                                oy9 oy9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(ky9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(ky9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + ky9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                oy9Var.b(sb.toString());
                                ky9 ky9Var10 = this.b;
                                ky9Var10.c.post(new zx9(ky9Var10, (byte) 4));
                                ky9 ky9Var11 = this.b;
                                k59 k59Var = ky9Var11.k;
                                vz9 vz9Var = ky9Var11.F;
                                wz9 wz9Var = ky9Var11.H;
                                xz9 xz9Var = ky9Var11.I;
                                Size size = ky9Var11.q;
                                ky9 ky9Var12 = this.b;
                                ((c0a) k59Var.b).i.post(new kz6(k59Var, new hy9(vz9Var, wz9Var, xz9Var, size, ky9Var12.N, ky9Var12.F()), z2, (byte) 21));
                                ky9 ky9Var13 = this.b;
                                if (z) {
                                    ky9Var13.o();
                                    return;
                                }
                                vz9 vz9Var2 = ky9Var13.E;
                                ky9 ky9Var14 = this.b;
                                if (vz9Var2 != ky9Var14.F) {
                                    ky9Var14.a0(ky9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            ky9 ky9Var15 = this.b;
                            if (ky9Var15.m0) {
                                ky9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (ky9Var15.I == xz9.FPS_60) {
                                ky9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                ky9Var15.N(e2);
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
