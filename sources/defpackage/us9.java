package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class us9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final at9 b;

    public us9(at9 at9Var, byte b) {
        this.a = b;
        this.b = at9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                if (at9Var.A == cameraCaptureSession) {
                    at9Var.A = null;
                    at9Var.C = null;
                    at9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (at9Var.z == cameraCaptureSession) {
                    at9Var.z = null;
                    at9Var.B = null;
                    at9Var.P = false;
                    at9Var.j.b("capture session closed");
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
                at9 at9Var = this.b;
                if (at9Var.k0 && at9Var.o0 != null && cameraCaptureSession.getDevice() == at9Var.o0) {
                    at9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                at9 at9Var2 = this.b;
                if (at9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    at9 at9Var3 = this.b;
                    if (device != at9Var3.y) {
                        at9Var2 = at9Var3;
                    } else {
                        if (at9Var3.z == cameraCaptureSession) {
                            at9Var3.z = null;
                            at9Var3.B = null;
                        }
                        if (at9Var3.U) {
                            at9 at9Var4 = this.b;
                            if (at9Var4.y != null && !at9Var4.Y) {
                                at9 at9Var5 = this.b;
                                if (at9Var5.k0) {
                                    at9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (at9Var5.I == ou9.FPS_60) {
                                    at9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    at9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                et9 et9Var = at9Var2.j;
                et9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        xs9 xs9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    at9 at9Var = this.b;
                    if (at9Var.k0 && at9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        at9 at9Var2 = this.b;
                        CameraDevice cameraDevice = at9Var2.o0;
                        if (device == cameraDevice && (surface = at9Var2.u) != null && (xs9Var = at9Var2.p0) != null) {
                            try {
                                at9Var2.A = cameraCaptureSession;
                                at9Var2.C = at9Var2.u(cameraDevice, surface, xs9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                at9 at9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, at9Var3.r1, at9Var3.n);
                                at9 at9Var4 = this.b;
                                at9Var4.m0 = true;
                                at9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + at9.x(this.b.E0));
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
                    at9 at9Var5 = this.b;
                    CameraDevice cameraDevice2 = at9Var5.y;
                    if (device2 == cameraDevice2) {
                        at9Var5.z = cameraCaptureSession;
                        try {
                            at9Var5.F = at9Var5.G;
                            if (cameraDevice2 != null && at9Var5.t != null) {
                                at9Var5.B = at9Var5.u(cameraDevice2, at9Var5.t, at9Var5.g(), true, true);
                                jt9 jt9Var = this.b.v;
                                if (jt9Var != null) {
                                    Handler handler = jt9Var.u;
                                    if (jt9Var.r0 && handler != null) {
                                        handler.post(new gt9(jt9Var, (byte) 0));
                                    }
                                }
                                at9 at9Var6 = this.b;
                                if (at9Var6.k0 && at9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (at9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = at9Var6.z;
                                CaptureRequest.Builder builder = at9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), at9Var6.r1, at9Var6.n);
                                }
                                at9 at9Var7 = this.b;
                                if (at9Var7.k0) {
                                    at9Var7.l0 = true;
                                }
                                if (!z) {
                                    at9Var7.W = false;
                                }
                                if (z2) {
                                    at9Var7.V = false;
                                }
                                at9Var7.X = z2;
                                et9 et9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(at9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(at9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + at9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                et9Var.b(sb.toString());
                                at9 at9Var8 = this.b;
                                at9Var8.c.post(new ps9(at9Var8, (byte) 4));
                                at9 at9Var9 = this.b;
                                yc9 yc9Var = at9Var9.k;
                                mu9 mu9Var = at9Var9.F;
                                nu9 nu9Var = at9Var9.H;
                                ou9 ou9Var = at9Var9.I;
                                Size size = at9Var9.q;
                                at9 at9Var10 = this.b;
                                ((tu9) yc9Var.b).i.post(new tv6(yc9Var, new ws9(mu9Var, nu9Var, ou9Var, size, at9Var10.N, at9Var10.E()), z2, (byte) 20));
                                at9 at9Var11 = this.b;
                                if (z) {
                                    at9Var11.n();
                                    return;
                                }
                                mu9 mu9Var2 = at9Var11.E;
                                at9 at9Var12 = this.b;
                                if (mu9Var2 != at9Var12.F) {
                                    at9Var12.Y(at9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            at9 at9Var13 = this.b;
                            if (at9Var13.k0) {
                                at9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (at9Var13.I == ou9.FPS_60) {
                                at9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                at9Var13.M(e2);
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
